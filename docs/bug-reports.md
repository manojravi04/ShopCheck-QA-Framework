# Bug reports: SauceDemo

Found on 24 December 2026 at https://www.saucedemo.com/ using Chrome 159 on Windows 11.

BUG-001 and BUG-002 affect the normal `standard_user`. The rest affect `problem_user`, an account SauceDemo provides with defects built in for testers to find. All accounts use the password `secret_sauce`.

Each bug has an automated check in [KnownBugsTest.java](../src/test/java/tests/KnownBugsTest.java). The check goes red when the bug is fixed, as a prompt to close the report.

| ID | Summary | User | Severity |
|---|---|---|---|
| [BUG-001](#bug-001-item-total-is-not-rounded) | Item total is not rounded | `standard_user` | Medium |
| [BUG-002](#bug-002-an-empty-cart-can-be-ordered) | An empty cart can be ordered | `standard_user` | Medium |
| [BUG-003](#bug-003-last-name-cannot-be-entered-at-checkout) | Last name cannot be entered at checkout | `problem_user` | Critical |
| [BUG-004](#bug-004-some-products-cannot-be-added-to-the-cart) | Some products cannot be added to the cart | `problem_user` | High |
| [BUG-005](#bug-005-items-cannot-be-removed-from-the-product-list) | Items cannot be removed from the product list | `problem_user` | Medium |
| [BUG-006](#bug-006-product-link-opens-the-wrong-product) | Product link opens the wrong product | `problem_user` | High |
| [BUG-007](#bug-007-sorting-has-no-effect) | Sorting has no effect | `problem_user` | Medium |
| [BUG-008](#bug-008-all-products-show-the-same-image) | All products show the same image | `problem_user` | Medium |

## BUG-001: Item total is not rounded

**Steps**
1. Log in as `standard_user`.
2. Add Sauce Labs Bike Light ($9.99), then Sauce Labs Fleece Jacket ($49.99).
3. Open the cart, select Checkout, fill in all fields and select Continue.

**Expected:** Item total is $59.98.

**Actual:** Item total is $59.980000000000004. Tax ($4.80) and Total ($64.78) are displayed correctly.

**Likely cause:** Prices are added as floating-point numbers and the item total is shown without rounding. It only appears for some combinations of prices, so a test using a single item would miss it.

![Order summary showing an item total of $59.980000000000004](images/bug-001-item-total.png)

## BUG-002: An empty cart can be ordered

**Steps**
1. Log in as `standard_user` and open the cart without adding anything.
2. Select Checkout, fill in all fields, select Continue, then Finish.

**Expected:** Checkout is unavailable, or a message says the cart is empty.

**Actual:** An order for $0.00 completes with "Thank you for your order!".

## BUG-003: Last name cannot be entered at checkout

**Steps**
1. Log in as `problem_user`, add Sauce Labs Backpack and go to checkout.
2. Enter "Manoj" as the first name, "Test" as the last name and "L6Y123" as the postal code.
3. Select Continue.

**Expected:** Each field holds what was typed and the order overview opens.

**Actual:** Text typed into Last Name replaces the First Name value, which ends up as "t". Last Name stays empty and "Error: Last Name is required" appears. This user cannot place an order.

![Checkout form with "t" as the first name, an empty last name and an error](images/bug-003-last-name.png)

## BUG-004: Some products cannot be added to the cart

**Steps**
1. Log in as `problem_user`.
2. Select Add to cart on Sauce Labs Fleece Jacket.

**Expected:** The button changes to Remove and the cart count shows 1.

**Actual:** Nothing happens. Sauce Labs Bolt T-Shirt and Test.allTheThings() T-Shirt (Red) behave the same way. The other three products can be added.

## BUG-005: Items cannot be removed from the product list

**Steps**
1. Log in as `problem_user`.
2. Add Sauce Labs Backpack and Sauce Labs Bike Light.
3. On the product list, select Remove on Sauce Labs Backpack.

**Expected:** The cart count drops to 1.

**Actual:** The cart count stays at 2.

## BUG-006: Product link opens the wrong product

**Steps**
1. Log in as `problem_user`.
2. Select the name Sauce Labs Backpack.

**Expected:** The details page for Sauce Labs Backpack opens.

**Actual:** The details page for Sauce Labs Fleece Jacket opens.

## BUG-007: Sorting has no effect

**Steps**
1. Log in as `problem_user`.
2. Choose "Name (Z to A)" from the sort menu.

**Expected:** Products are listed from Z to A.

**Actual:** The order does not change. The two price options have no effect either.

## BUG-008: All products show the same image

**Steps**
1. Log in as `problem_user` and look at the product list.

**Expected:** Each product shows its own picture.

**Actual:** All six products show the same picture of a dog.

![Product list where every product has the same dog picture](images/bug-008-images.png)
