pragma solidity ^0.8.30;

contract bank {
    uint256 balance = 0;
    address public accOwner;

    constructor() {
        accOwner = msg.sender;
    }

    function deposit() public payable {
        require(accOwner == msg.sender, "You are not the account owner");
        require(msg.value > 0, "You are balance is less ");
        balance += msg.value;
    }

    function withdraw() public payable {
        require(accOwner == msg.sender, "You are not the acoount owner");
        require(msg.value > 0, "heihreurh");
        balance -= msg.value;
    }

    function display() public view returns (uint256){
        
    }
}
