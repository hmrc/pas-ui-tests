/*
 * Copyright 2026 HM Revenue & Customs
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package uk.gov.hmrc.ui.pages

import org.openqa.selenium.By
import uk.gov.hmrc.ui.pages.BasePage

object WhenDidYouStopEmployingPeople extends BasePage {

  override def pageUrl: String = "appeal-a-cis-penalty/you-told-us-you-are-no-longer-a-cis-contractor"

  override def pageTitle: String =
    "When did you stop employing people? - Appeal a PAYE Penalty - GOV.UK"

  val day: String = "value.day"

  val month: String = "value.month"

  val year: String = "value.year"

  val dayInput: String = "10"

  val dayInputCYA: String = "21"

  val monthInput: String = "02"

  val monthInputCYA: String = "07"

  val yearInput: String = "2026"

  val yearInputCYA: String = "2022"

  def enterWhenDidYouStopEmployingPeople(): Unit = inputDateMonthAndYear(
    By.id(day),
    By.id(month),
    By.id(year),
    dayInput,
    monthInput,
    yearInput
  )

  def enterWhenDidYouStopEmployingPeopleCYA(): Unit = inputDateMonthAndYear(
    By.id(day),
    By.id(month),
    By.id(year),
    dayInputCYA,
    monthInputCYA,
    yearInputCYA
  )
}
