/*
 * Licensed under the Apache License, Version 2.0 (the "License"); you may not
 * use this file except in compliance with the License. You may obtain a copy of
 * the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS, WITHOUT
 * WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied. See the
 * License for the specific language governing permissions and limitations under
 * the License.
 */
package org.javamoney.moneta.spi;

import org.javamoney.moneta.Money;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import javax.money.Monetary;
import javax.money.MonetaryRounding;
import javax.money.RoundingQueryBuilder;
import java.math.BigDecimal;

import static org.testng.Assert.assertEquals;

public class DefaultCashRoundingTest {

    @DataProvider
    public Object[][] cashAmounts() {
        return new Object[][] {
                {"CHF", "1.03", "1.05"},
                {"CHF", "-1.03", "-1.05"},
                {"CHF", "-1.02", "-1.00"},
                {"CHF", "-1.05", "-1.05"},
                {"NOK", "1.50", "2.00"},
                {"NOK", "-1.50", "-2.00"},
                {"NOK", "-1.49", "-1.00"}
        };
    }

    @Test(dataProvider = "cashAmounts")
    public void roundsToNearestCashIncrement(String currency, String amount, String expected) {
        MonetaryRounding rounding = Monetary.getRounding(RoundingQueryBuilder.of()
                .setCurrency(Monetary.getCurrency(currency)).set("cashRounding", true).build());

        assertEquals(Money.of(new BigDecimal(amount), currency).with(rounding),
                Money.of(new BigDecimal(expected), currency));
    }
}
