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

object SendYourAppeal extends BasePage {

  override def pageUrl: String = "cis-paye-penalties-and-appeals/send-your-appeal"

  override def pageTitle: String =
    "Send your appeal - Appeal a CIS Penalty - GOV.UK"

  val reasonForAppeal = "a[href = '/appeal-a-cis-penalty/reason-for-appeal/change']"

  val excuseEndDateKnown = "a[href = '/appeal-a-cis-penalty/add-reasonable-excuse-end-date/change']"

  val reasonableExcuseEndDate = "a[href = '/appeal-a-cis-penalty/enter-reasonable-excuse-end-date/change']"

  val cisContractorEndDate = "a[href = '/appeal-a-cis-penalty/you-told-us-you-are-no-longer-a-cis-contractor/change']"

  val whenDidYouFileTheReturn = "a[href = '/appeal-a-cis-penalty/when-did-you-file-the-return/change']"

  val cisAdditionalDetails = "a[href = '/appeal-a-cis-penalty/additional-details/change']"

  def clickReasonForAppeal(): Unit = click(By.cssSelector(reasonForAppeal))

  def clickExcuseEndDateKnown(): Unit = click(By.cssSelector(excuseEndDateKnown))

  def clickReasonableExcuseEndDate(): Unit = click(By.cssSelector(reasonableExcuseEndDate))

  def clickCISContractorEndDate(): Unit = click(By.cssSelector(cisContractorEndDate))

  def clickWhenDidYouFileTheReturn(): Unit = click(By.cssSelector(whenDidYouFileTheReturn))

  def clickCISAdditionalDetails(): Unit = click(By.cssSelector(cisAdditionalDetails))
}
