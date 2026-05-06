const hre = require("hardhat");

async function main() {
  const PaymentLedger = await hre.ethers.getContractFactory("PaymentLedger");
  const ledger = await PaymentLedger.deploy();

  await ledger.waitForDeployment();

  console.log(
    `PaymentLedger deployed to: ${await ledger.getAddress()}`
  );
}

main().catch((error) => {
  console.error(error);
  process.exitCode = 1;
});
