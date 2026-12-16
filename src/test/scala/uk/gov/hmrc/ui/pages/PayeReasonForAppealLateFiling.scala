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

import uk.gov.hmrc.ui.pages.BasePage

object PayeReasonForAppealLateFiling extends BasePage {

  override def pageUrl: String = "appeal-a-paye-penalty/reason-for-appeal"

  override def pageTitle: String =
    "What is the main reason for appealing this penalty? - Appeal a PAYE Penalty - GOV.UK"

  val hmrcDidNotApplyTemporary: String = "#value_0"

  val hmrcFilingExpectation: String = "#value_1"

  val didNotPayEmployees: String = "#value_2"

  val filedReturnOnTime: String = "#value_3"

  val filedReturnedWithIncorrectInformation: String = "#value_4"

  val seriousOrLifeThreateningIllness: String = "#value_5"

  val issuesWithComputerOrSoftware: String = "#value_6"

  val hadNoEmployeesDuringPenaltyPeriod: String = "#value_7"

  val victimOfACrime: String = "#value_8"

  val someoneCloseDied: String = "#value_9"

  val fireFloodOrNaturalDisaster: String = "#value_10"

  val noneOfThese: String = "#value_12"
}
