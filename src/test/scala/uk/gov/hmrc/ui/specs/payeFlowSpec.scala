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

package uk.gov.hmrc.ui.specs

import org.openqa.selenium.By
import org.scalatest.featurespec.AnyFeatureSpec
import org.scalatest.verbs.ShouldVerb
import org.scalatest.{BeforeAndAfterAll, BeforeAndAfterEach, GivenWhenThen}
import uk.gov.hmrc.selenium.webdriver.Driver.instance
import uk.gov.hmrc.selenium.webdriver.{Browser, ScreenshotOnFailure}
import uk.gov.hmrc.ui.pages.*
import uk.gov.hmrc.ui.util.Users.LoginTypes.HASDIRECT
import uk.gov.hmrc.ui.util.Users.UserTypes.{Agent, Organisation}

class payeFlowSpec
    extends AnyFeatureSpec
    with BaseSpec
    with GivenWhenThen
    with ShouldVerb
    with BeforeAndAfterAll
    with BeforeAndAfterEach
    with Browser
    with ScreenshotOnFailure {

  Feature("PAYE Penalties and Appeals Flow") {

    Scenario("PAYE Penalties and Appeals Flow - Late Filing Penalty - for excuse group 1 - TTP") {

      Given("the user is logged in through the AuthWizard page")
      AuthWizard.login(
        HASDIRECT,
        Organisation,
        "Organisation",
        "IR-PAYE",
        "TaxOfficeNumber",
        "100",
        "TaxOfficeReference",
        "MZ00001",
        route = "appeal-a-paye-penalty"
      )
      Then("the PAYEAppealablePenalties page is shown")
      PAYEAppealablePenalties.verifyPageTitle(PAYEAppealablePenalties.pageTitle)

      When("the user selects a penalty id to begin appealing")
      PAYEAppealablePenalties.clickPenaltyID()
      Then("the BeforeYouStart page is shown")
      PAYEBeforeYouStart.verifyPageTitle(PAYEBeforeYouStart.pageTitle)

      When("the user starts the appeal")
      PAYEBeforeYouStart.clickStartTheAppealButton()
      Then("the PAYE What is the main reason for this appeal page is shown")
      PayeReasonForAppealLatePayment.verifyPageTitle(PayeReasonForAppealLatePayment.pageTitle)

      When("the user selects hmrc's online services are unavailable as the reason for appealing")
      PayeReasonForAppealLatePayment.radioButton(PayeReasonForAppealLatePayment.timeToPayArrangement)
      PayeReasonForAppealLatePayment.clickContinueButton()
      Then("the PayeAdditionalDetails page is shown")
      PayeAdditionalDetails.verifyPageTitle(PayeAdditionalDetails.pageTitle)

      When("the user provides more details about their reason for appealing")
      PayeAdditionalDetails.input(
        By.id(PayeAdditionalDetails.reasonForAppeal),
        PayeAdditionalDetails.reasonForAppealInput
      )

    }

    Scenario("PAYE Penalties and Appeals Flow for excuse group 2 - Someone close died") {

      Given("the user is logged in through the AuthWizard page")
      AuthWizard.login(
        HASDIRECT,
        Organisation,
        "Organisation",
        "IR-PAYE",
        "TaxOfficeNumber",
        "100",
        "TaxOfficeReference",
        "MZ00002",
        route = "appeal-a-paye-penalty"
      )
      Then("the PAYEAppealablePenalties page is shown")
      PAYEAppealablePenalties.verifyPageTitle(PAYEAppealablePenalties.pageTitle)

      When("the user selects a penalty id to begin appealing")
      PAYEAppealablePenalties.clickPenaltyID2()
      Then("the BeforeYouStart page is shown")
      PAYEBeforeYouStart.verifyPageTitle(PAYEBeforeYouStart.pageTitle)

      When("the user starts the appeal")
      PAYEBeforeYouStart.clickStartTheAppealButton()
      Then("the PAYEReasonForAppeal page is shown")
      PayeReasonForAppealLateFiling.verifyPageTitle(PayeReasonForAppealLateFiling.pageTitle)

      When("the user selects someone close to me died as the reason for appealing")
      PayeReasonForAppealLateFiling.radioButton(PayeReasonForAppealLateFiling.someoneCloseDied)
      PayeReasonForAppealLateFiling.clickContinueButton()
      Then("the PAYEEnterReasonableExcuseEndDate page is shown")
      PAYEEnterReasonableExcuseEndDate.verifyPageTitle(PAYEEnterReasonableExcuseEndDate.pageTitle)

      When("the user provides their reasonable excuse end date")
      PAYEEnterReasonableExcuseEndDate.enterReasonableExcuseEndDate()
      PAYEEnterReasonableExcuseEndDate.clickContinueButton()
      Then("the PayeAdditionalDetails page is shown")
      PayeAdditionalDetails.verifyPageTitle(PayeAdditionalDetails.pageTitle)

      When("the user provides more details about their reason for appealing")
      PayeAdditionalDetails.input(
        By.id(PayeAdditionalDetails.reasonForAppeal),
        PayeAdditionalDetails.reasonForAppealInput
      )
    }

    Scenario("PAYE Penalties and Appeals Flow for excuse group 3 - None of these") {

      Given("the user is logged in through the AuthWizard page")
      AuthWizard.login(
        HASDIRECT,
        Organisation,
        "Organisation",
        "IR-PAYE",
        "TaxOfficeNumber",
        "100",
        "TaxOfficeReference",
        "MZ00004",
        route = "appeal-a-paye-penalty"
      )
      Then("the PAYEAppealablePenalties page is shown")
      PAYEAppealablePenalties.verifyPageTitle(PAYEAppealablePenalties.pageTitle)

      When("the user selects a penalty id to begin appealing")
      PAYEAppealablePenalties.clickPenaltyID()
      Then("the BeforeYouStart page is shown")
      PAYEBeforeYouStart.verifyPageTitle(PAYEBeforeYouStart.pageTitle)

      When("the user starts the appeal")
      PAYEBeforeYouStart.clickStartTheAppealButton()
      Then("the PAYEReasonForAppeal page is shown")
      PayeReasonForAppealLateFiling.verifyPageTitle(PayeReasonForAppealLateFiling.pageTitle)

      When("the user selects none of these as the reason for appealing")
      PayeReasonForAppealLateFiling.radioButton(PayeReasonForAppealLateFiling.noneOfThese)
      PayeReasonForAppealLateFiling.clickContinueButton()
      Then("the PAYEAddReasonableExcuseEndDate page is shown")
      PAYEAddReasonableExcuseEndDate.verifyPageTitle(PAYEAddReasonableExcuseEndDate.pageTitle)

      When("the user confirms they know when their reasonable excuse ended")
      PAYEAddReasonableExcuseEndDate.radioButton(PAYEAddReasonableExcuseEndDate.yes)
      PAYEAddReasonableExcuseEndDate.clickContinueButton()
      Then("the PAYEEnterReasonableExcuseEndDate page is shown")
      PAYEEnterReasonableExcuseEndDate.verifyPageTitle(PAYEEnterReasonableExcuseEndDate.pageTitle)

      When("the user provides their reasonable excuse end date")
      PAYEEnterReasonableExcuseEndDate.enterReasonableExcuseEndDate()
      PAYEEnterReasonableExcuseEndDate.clickContinueButton()
      Then("the PayeAdditionalDetails page is shown")
      PayeAdditionalDetails.verifyPageTitle(PayeAdditionalDetails.pageTitle)

      When("the user provides more details about their reason for appealing")
      PayeAdditionalDetails.input(
        By.id(PayeAdditionalDetails.reasonForAppeal),
        PayeAdditionalDetails.reasonForAppealInput
      )

    }

    Scenario("PAYE Penalties and Appeals Flow for excuse group 4 - no employees") {

      Given("the user is logged in through the AuthWizard page")
      AuthWizard.login(
        HASDIRECT,
        Organisation,
        "Organisation",
        "IR-PAYE",
        "TaxOfficeNumber",
        "100",
        "TaxOfficeReference",
        "MZ00001",
        route = "appeal-a-paye-penalty"
      )
      Then("the PAYEAppealablePenalties page is shown")
      PAYEAppealablePenalties.verifyPageTitle(PAYEAppealablePenalties.pageTitle)

      When("the user selects a penalty id to begin appealing")
      PAYEAppealablePenalties.clickPenaltyID()
      Then("the BeforeYouStart page is shown")
      PAYEBeforeYouStart.verifyPageTitle(PAYEBeforeYouStart.pageTitle)

      When("the user starts the appeal")
      PAYEBeforeYouStart.clickStartTheAppealButton()
      Then("the PAYEReasonForAppeal page is shown")
      PayeReasonForAppealLateFiling.verifyPageTitle(PayeReasonForAppealLateFiling.pageTitle)

      When("the user selects i had no employees during the penalty period as the reason for appealing")
      PayeReasonForAppealLateFiling.radioButton(PayeReasonForAppealLateFiling.hadNoEmployeesDuringPenaltyPeriod)
      PayeReasonForAppealLateFiling.clickContinueButton()
      Then("the WhenDidYouStopEmployingPeople page is shown")
      WhenDidYouStopEmployingPeople.verifyPageTitle(WhenDidYouStopEmployingPeople.pageTitle)

      When("the user provides the date they stopped employing people")
      WhenDidYouStopEmployingPeople.enterWhenDidYouStopEmployingPeople()
      WhenDidYouStopEmployingPeople.clickContinueButton()
      Then("the PayeAdditionalDetails page is shown")
      PayeAdditionalDetails.verifyPageTitle(PayeAdditionalDetails.pageTitle)

      When("the user provides more details about their reason for appealing")
      PayeAdditionalDetails.input(
        By.id(PayeAdditionalDetails.reasonForAppeal),
        PayeAdditionalDetails.reasonForAppealInput
      )

    }

    Scenario("PAYE Penalties and Appeals Flow with Agent login") {

      Given("the user is logged in through the AuthWizard page")
      AuthWizard.login(
        HASDIRECT,
        Agent,
        "Agent",
        "IR-PAYE-AGENT",
        "IRAgentReference",
        "AGT123",
        route = "paye/org/100/MZ00001/appeal"
      )
      Then("the PAYEAppealablePenalties page is shown")
      PAYEAppealablePenalties.verifyPageTitle(PAYEAppealablePenalties.pageTitle)

      When("the user selects a penalty id to begin appealing")
      PAYEAppealablePenalties.clickPenaltyID()
      Then("the BeforeYouStart page is shown")
      PAYEBeforeYouStart.verifyPageTitle(PAYEBeforeYouStart.pageTitle)

      When("the user starts the appeal")
      PAYEBeforeYouStart.clickStartTheAppealButton()
      Then("the PAYEReasonForAppeal page is shown")
      PayeReasonForAppealLateFiling.verifyPageTitle(PayeReasonForAppealLateFiling.pageTitle)

      When("the user selects i had no employees during the penalty period as the reason for appealing")
      PayeReasonForAppealLateFiling.radioButton(PayeReasonForAppealLateFiling.hadNoEmployeesDuringPenaltyPeriod)
      PayeReasonForAppealLateFiling.clickContinueButton()
      Then("the WhenDidYouStopEmployingPeople page is shown")
      WhenDidYouStopEmployingPeople.verifyPageTitle(WhenDidYouStopEmployingPeople.pageTitle)

      When("the user provides the date they stopped employing people")
      WhenDidYouStopEmployingPeople.enterWhenDidYouStopEmployingPeople()
    }
  }
}
