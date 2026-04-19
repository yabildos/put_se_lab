# Auction system

## Introduction

Specification of functional requirements as part of computerisation of the product sale process based on the auction mechanism.

## Business processes

---
<a id="bc1"></a>
### BC1: Auction sale

**Actors:** [Seller](#ac1), [Buyer](#ac2)

**Description:** Business process describing a sale by the auction mechanism.

**Main scenario:**
1. [Seller](#ac1) offers the product at an auction. ([UC1](#uc1))
2. [Buyer](#ac2) offers a bid for the product that is higher than the currently highest bid. ([BR1](#br1)) ([UC5](#uc5))
3. [Buyer](#ac2) wins the auction ([BR2](#br2)) ([UC6](#uc6))
4. [Buyer](#ac2) transfers the amount due to the Seller. ([UC7](#uc7))
5. [Seller](#ac1) transfers the product to the Buyer. ([UC2](#uc2))

**Alternative scenarios:** 2.A. Buyer's bid has been outbid and [Buyer](#ac2) wants to outbid the current highest bid.
* 2.A.1. Continue at step 2. ([UC5](#uc5))

3.A. Auction time has elapsed and [Buyer](#ac2) has lost the auction. ([BR2](#br2)) ([UC6](#uc6))
* 3.A.1. End of use case.

---

## Actors

<a id="ac1"></a>
### AC1: Seller

A person offering goods at an auction.

<a id="ac2"></a>
### AC2: Buyer

A person intending to purchase a product at an auction.

## User level use cases

### Actors and their goals 

[Seller](#ac1):
* [UC1](#uc1): Offering a product at an auction
* [UC2](#uc2): Transferring product to the buyer
* [UC3](#uc3): Receiving payment from the buyer
* [UC8](#uc8): Managing auctions.
* [UC9](#uc9): Handling product returns.

[Buyer](#ac2):
* [UC5](#uc5): Bidding on a product
* [UC6](#uc6): Winning an auction
* [UC7](#uc7): Making payment for the won auction
* [UC4](#uc4): Handling outbid scenarios
* [UC10](#uc10): Managing bids.
* [UC11](#uc11): View auction history.

---
<a id="uc1"></a>
### UC1: Offering a product at an auction

**Actors:** [Seller](#ac1)

**Main scenario:**
1. [Seller](#ac1) reports to the system the willingness to offer the product up at an auction.
2. System asks for the product data and initial price.
3. [Seller](#ac1) provides product data and the initial price.
4. System verifies data correctness.
5. System informs that the product has been successfully put up for auction.

**Alternative scenarios:** 4.A. Incorrect or incomplete product data has been entered.
* 4.A.1. informs about incorrectly entered data.
* 4.A.2. Continue at step 2.

---

<a id="uc2"></a>
### UC2: Transferring product to the buyer

**Actors:** [Seller](#ac1), [Buyer](#ac2)

**Main scenario:**
1. After a successful completion of an auction where [Buyer](#ac2) has won ([UC6](#uc6)), [Seller](#ac1) receives notification from the system.
2. [Seller](#ac1) accesses the system and verifies the auction details.
3. [Seller](#ac1) prepares the product for transfer.
4. [Seller](#ac1) communicates with [Buyer](#ac2) to arrange the transfer logistics.
5. [Seller](#ac1) updates the status of the auction in the system.
6. [Seller](#ac1) completes the transfer of the product to [Buyer](#ac2) as agreed upon.
7. [Seller](#ac1) confirms the completion of the product transfer in the system.

**Alternative scenarios:** 6.A. Dissimilarities in product's condition or issues with transfer process.
* 6.A.1. [Seller](#ac1) communicates with [Buyer](#ac2) to resolve the issue.
* 6.A.2  [Seller](#ac1) updates the auction status in the system to indicate a delay in the transfer process.
* 6.A.3  The transfer process continues once the issues are resolved.

---

<a id="uc3"></a>
### UC3: Receiving payment from the buyer

**Actors:** [Seller](#ac1)

**Main scenario:**
1. [Seller](#ac1) receives notification of auction completion from the system.
2. [Seller](#ac1) accesses the system and navigates to the auction details.
3. [Seller](#ac1) verifies auction details, including the winning bid and buyer information.
4. [Seller](#ac1) initiates the payment process.
5. System prompts Seller to choose a payment method.
6. [Seller](#ac1) provides payment details.
7. System processes payment transaction and confirms receipt.
8. [Seller](#ac1) updates auction status in the system to indicate payment received.

**Alternative scenarios:** * 5.A. If [Buyer](#ac2)'s payment method fails, system notifies [Seller](#ac1) to follow up with the buyer.

---

<a id="uc4"></a>
### UC4: Handling Outbid Scenarios

**Actors:** [Buyer](#ac2)

**Main scenario:**
1. System notifies [Buyer](#ac2) of a new bid exceeding their current highest bid.
2. [Buyer](#ac2) evaluates the bid and decides whether to outbid.
3. If [Buyer](#ac2) decides to outbid, they access the system and navigate to auction details.
4. [Buyer](#ac2) submits a higher bid. ([BR1](#br1))
5. System updates auction listing with the new highest bid.
6. If [Buyer](#ac2) chooses not to outbid, system confirms outbid status.

**Alternative scenarios:** * 2.A. If [Buyer](#ac2) decides not to bid higher, auction continues with current highest bid until duration ends.

---

<a id="uc5"></a>
### UC5: Bidding on a Product

**Actors:** [Buyer](#ac2)

**Main scenario:**
1. [Buyer](#ac2) accesses system and views auction listing.
2. [Buyer](#ac2) reviews product details and current highest bid.
3. [Buyer](#ac2) selects option to place bid.
4. System prompts [Buyer](#ac2) to enter bid amount higher than current highest bid. ([BR1](#br1))
5. [Buyer](#ac2) enters bid amount and confirms bid.
6. System validates bid amount and updates auction listing.
7. System notifies Seller and potential buyers of new bid.

**Alternative scenarios:** * 4.A. If bid amount entered is lower than current highest bid or invalid, system prompts [Buyer](#ac2) to correct amount.

---

<a id="uc6"></a>
### UC6: Winning an Auction

**Actors:** [Buyer](#ac2)

**Main scenario:**
1. [Buyer](#ac2) participates in auction by placing bids.
2. When auction ends, system identifies [Buyer](#ac2) with highest bid as winner. ([BR2](#br2))
3. System notifies winning [Buyer](#ac2) and prompts payment process.
4. [Buyer](#ac2) accesses system to verify auction details and payment instructions.
5. [Buyer](#ac2) selects option to make payment and chooses payment method.
6. [Buyer](#ac2) provides payment details and confirms payment.
7. System processes payment transaction and confirms auction completion to [Buyer](#ac2).

**Alternative scenarios:** * 2.A. If no bids are placed during auction duration, system notifies [Buyer](#ac2) that auction ended without a winner.

---

<a id="uc7"></a>
### UC7: Making Payment for the Won Auction

**Actors:** [Buyer](#ac2)

**Main scenario:**
1. [Buyer](#ac2) receives notification of winning auction and requirement to make payment.
2. [Buyer](#ac2) accesses system and navigates to auction details.
3. [Buyer](#ac2) verifies auction details, including winning bid and seller information.
4. [Buyer](#ac2) initiates payment process.
5. System prompts [Buyer](#ac2) to select payment method.
6. [Buyer](#ac2) provides payment details.
7. System processes payment transaction and confirms completion.
8. [Buyer](#ac2) updates auction status in system to indicate payment made.

**Alternative scenarios:** * 5.A. If selected payment method fails, system notifies [Buyer](#ac2) to choose alternative method to complete transaction.

---

## Business objects (also known as domain or IT objects)

### BO1: Auction

The auction is a form of concluding a sale and purchase transaction in which the Seller specifies the starting bid of the product, while the Buyers may offer their own purchase offer, each time proposing a bid higher than the currently offered bid. The auction ends after a specified period of time. If at least one purchase offer has been submitted, the product is purchased by the Buyer who offered the highest bid. 

### BO2: Product

A physical or digital item to be auctioned.

### BO3: Transaction

The Payment represents the financial transaction conducted between the buyer and the seller upon the successful completion of an auction.

## Business rules

<a id="br1"></a>
### BR1: Bidding at auction

Bidding at auction requires submitting an amount higher than current by a minimum of EUR 1.00

<a id="br2"></a>
### BR2: Winning an auction

Auction is won by [Buyer](#ac2) who submitted the highest bid before the end of the auction (time expires).

## CRUDL Matrix

| Use case                                  | Auction | Product | Payment     |
| ----------------------------------------- | ------- | ------- | ----------- |
| UC1: Offering a product at an auction     |    C    |    C    |      -      |
| UC2: Transferring product to the buyer    |   R,U   |    R    |      -      |
| UC3: Receiving payment from the buyer     |   R,U   |    R    |     C,R     | 
| UC4: Handling outbid scenarios            |   R,U   |    R    |      -      |
| UC5: Bidding on a product                 |   R,U   |    R    |      -      |
| UC6: Winning an auction                   |   R,U   |    R    |      -      |
| UC7: Making payment for the won auction   |   R,U   |    R    |     C,R     |
| UC8: Managing auctions                    |   R,U   |    -    |      -      |
| UC9: Handling product returns             |    -    |   R,U   |      -      |
| UC10: Managing bids                       |   R,U   |    -    |      -      |
| UC11: View auction history                |    R    |    -    |      -      |