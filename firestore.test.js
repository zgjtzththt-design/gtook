const {
  initializeTestEnvironment,
  assertFails,
  assertSucceeds,
} = require("@firebase/rules-unit-testing");
const { test, before, after, beforeEach } = require("node:test");
const fs = require("node:fs");

let testEnv;
const PROJECT_ID = process.env.GCP_PROJECT || "demo-no-project";
const ALICE_UID = "alice_123";
const BOB_UID = "bob_456";

const [emulatorHost, emulatorPortStr] = (process.env.FIRESTORE_EMULATOR_HOST || "127.0.0.1:8085").split(":");
const emulatorPort = parseInt(emulatorPortStr, 10);

function validCompanyPayload(uid) {
  const now = new Date(Date.now() - 2000);
  return {
    userId: uid,
    name: "نوفا تيك",
    logoId: "NOVA",
    brandColorHex: "#00E5FF",
    focusStrategy: "FLAGSHIP",
    cash: 250000,
    totalRevenue: 0,
    totalProfit: 0,
    fans: 1000,
    reputation: 3.5,
    quarter: 1,
    year: 1,
    unlockedTechs: ["BASE_CHIPS", "BASE_CAM"],
    marketTrend: "DEMAND_5G",
    createdAt: now,
    updatedAt: now,
  };
}

function validPhonePayload(uid) {
  const now = new Date(Date.now() - 2000);
  return {
    userId: uid,
    companyId: "main",
    name: "Nova X1",
    tier: "MIDRANGE",
    bodyMaterial: "ALUMINUM",
    colorId: "CYAN_TITAN",
    screenType: "AMOLED_FHD",
    refreshRateHz: 120,
    cutoutStyle: "PUNCH_HOLE",
    processorId: "VOLTSNAP_6",
    ramGb: 8,
    storageGb: 256,
    cameraId: "DUAL_50MP",
    osId: "OPEN_PHONE_OS",
    batteryMah: 5000,
    chargingWatts: 45,
    supports5g: true,
    waterResistance: "IP67",
    wirelessCharging: false,
    underDisplayFingerprint: true,
    stereoDolby: true,
    headphoneJack: false,
    nfcSupport: true,
    vaporCooling: false,
    boxStyle: "STANDARD",
    accCharger: true,
    accBraidedCable: true,
    accCase: true,
    accEarbuds: false,
    accStickers: true,
    unitCost: 280,
    sellingPrice: 549,
    overallScore: 82,
    criticSummary: "هاتف متوازن مع شاحن في العلبة",
    unitsSold: 0,
    revenue: 0,
    netProfit: 0,
    activeOnMarket: true,
    launchedQuarter: 1,
    createdAt: now,
    updatedAt: now,
  };
}

before(async () => {
  const rules = fs.readFileSync("./firestore.rules", "utf8");
  testEnv = await initializeTestEnvironment({
    projectId: PROJECT_ID,
    firestore: {
      rules,
      host: emulatorHost,
      port: emulatorPort,
    },
  });
});

after(async () => {
  if (testEnv) {
    await testEnv.cleanup();
  }
});

beforeEach(async () => {
  if (testEnv) {
    await testEnv.clearFirestore();
  }
});

test("Unauthenticated user cannot read or write companies or phones", async () => {
  const unauthDb = testEnv.unauthenticatedContext().firestore();
  await assertFails(unauthDb.collection("users").doc(ALICE_UID).collection("companies").get());
  await assertFails(
    unauthDb.collection("users").doc(ALICE_UID).collection("companies").doc("main").set(validCompanyPayload(ALICE_UID))
  );
  await assertFails(unauthDb.collection("users").doc(ALICE_UID).collection("phones").get());
});

test("Owner can create, list, and partially update company and phone", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const companyRef = aliceDb.collection("users").doc(ALICE_UID).collection("companies").doc("main");
  const phoneRef = aliceDb.collection("users").doc(ALICE_UID).collection("phones").doc("phone_1");

  await assertSucceeds(companyRef.set(validCompanyPayload(ALICE_UID)));
  await assertSucceeds(aliceDb.collection("users").doc(ALICE_UID).collection("companies").get());
  await assertSucceeds(
    companyRef.update({
      cash: 310000,
      totalRevenue: 90000,
      totalProfit: 60000,
      fans: 2500,
      reputation: 4.1,
      quarter: 2,
      year: 1,
      unlockedTechs: ["BASE_CHIPS", "BASE_CAM", "TECH_3NM"],
      marketTrend: "DEMAND_CAMERA",
      updatedAt: new Date(Date.now() - 500),
    })
  );

  await assertSucceeds(phoneRef.set(validPhonePayload(ALICE_UID)));
  await assertSucceeds(aliceDb.collection("users").doc(ALICE_UID).collection("phones").get());
  await assertSucceeds(
    phoneRef.update({
      unitsSold: 1200,
      revenue: 658800,
      netProfit: 322800,
      activeOnMarket: true,
      updatedAt: new Date(Date.now() - 500),
    })
  );
});

test("Cross-user access is strictly denied", async () => {
  await testEnv.withSecurityRulesDisabled(async (ctx) => {
    await ctx.firestore().collection("users").doc(BOB_UID).collection("companies").doc("main").set(validCompanyPayload(BOB_UID));
    await ctx.firestore().collection("users").doc(BOB_UID).collection("phones").doc("p1").set(validPhonePayload(BOB_UID));
  });

  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  await assertFails(aliceDb.collection("users").doc(BOB_UID).collection("companies").get());
  await assertFails(aliceDb.collection("users").doc(BOB_UID).collection("companies").doc("main").get());
  await assertFails(aliceDb.collection("users").doc(BOB_UID).collection("phones").doc("p1").update({ sellingPrice: 99 }));
});

test("Rejects shadow ghost fields, @DocumentId id injection, and immutable field tampering", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const companyRef = aliceDb.collection("users").doc(ALICE_UID).collection("companies").doc("main");
  await assertSucceeds(companyRef.set(validCompanyPayload(ALICE_UID)));

  // Reject ghost field
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).collection("phones").doc("phone_bad").set({
      ...validPhonePayload(ALICE_UID),
      isAdmin: true,
    })
  );

  // Reject explicit id field (@DocumentId parity)
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).collection("phones").doc("phone_id_bad").set({
      ...validPhonePayload(ALICE_UID),
      id: "phone_id_bad",
    })
  );

  // Reject tampering createdAt
  await assertFails(
    companyRef.update({
      createdAt: new Date(Date.now() - 500),
      updatedAt: new Date(Date.now() - 500),
    })
  );

  // Reject future timestamp
  const futurePayload = validCompanyPayload(ALICE_UID);
  futurePayload.createdAt = new Date(Date.now() + 60000);
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).collection("companies").doc("future_co").set(futurePayload)
  );
});
