var mlrLangInUse;

var mlr = function ({
                      dropID = "mbPOCControlsLangDrop",
                      stringAttribute = "data-mlr-text",
                      chosenLang = "English",
                      mLstrings = MLstrings,
                      countryCodes = false,
                      countryCodeData = [],
                    } = {}) {
  const root = document.documentElement;

  var listOfLanguages = Object.keys(Object.keys(mLstrings)[0]);
  if (localStorage['mlrLangInUse'] != undefined && localStorage['mlrLangInUse'])
    chosenLang = localStorage['mlrLangInUse'];

  mlrLangInUse = chosenLang;

  (function createMLDrop() {

    jQuery(document).ready(function () {
      resolveAllMLStrings();
    });

    var mbPOCControlsLangDrop = document.getElementById(dropID);
    if (!mbPOCControlsLangDrop)
      return;
    mbPOCControlsLangDrop.innerHTML = "";
    countryCodeData.forEach((lang, langidx) => {
      let HTMLoption = document.createElement("option");
      HTMLoption.value = lang.name;
      HTMLoption.textContent = lang.show_name;
      mbPOCControlsLangDrop.appendChild(HTMLoption);
      if (lang.name === chosenLang) {
        mbPOCControlsLangDrop.value = lang.name;
      }
    });
    mbPOCControlsLangDrop.addEventListener("change", function (e) {
      mlrLangInUse = mbPOCControlsLangDrop[mbPOCControlsLangDrop.selectedIndex].value;
      localStorage['mlrLangInUse'] = mlrLangInUse;
      resolveAllMLStrings();
      if (countryCodes === true) {
        if (!Array.isArray(countryCodeData) || !countryCodeData.length) {
          console.warn("Cannot access strings for language codes");
          return;
        }
        root.setAttribute("lang", updateCountryCodeOnHTML().code);
      }
    });
  })();

  function updateCountryCodeOnHTML() {
    return countryCodeData.find(this2Digit => this2Digit.name === mlrLangInUse);
  }

  function resolveAllMLStrings() {
    let stringsToBeResolved = document.querySelectorAll(`[${stringAttribute}]`);
    stringsToBeResolved.forEach(stringToBeResolved => {
      tr_id = stringToBeResolved.getAttribute(stringAttribute);
      tr = false;
      let resolvedText;
      if (tr_id != '') {
        resolvedText = resolveMLStringId(tr_id, mLstrings);
        if (resolvedText != '')
          tr = true;
      }
      if (!tr) {
        let originaltextContent = stringToBeResolved.innerHTML;
        resolvedText = resolveMLString(originaltextContent, mLstrings);
      }
      stringToBeResolved.innerHTML = resolvedText;
    });
  }
};

function resolveMLStringId(stringToBeResolvedId, mLstrings) {
  if (mLstrings == undefined)
    mLstrings = MLstrings;
  if (mLstrings[stringToBeResolvedId] != undefined) {
    if (mLstrings[stringToBeResolvedId][mlrLangInUse] != undefined && mLstrings[stringToBeResolvedId][mlrLangInUse] != '') {
      return mLstrings[stringToBeResolvedId][mlrLangInUse];
    }
    return '';
  } else {
    return '';
  }
}

function resolveMLString(stringToBeResolved, mLstrings) {
  if (mLstrings == undefined)
    mLstrings = MLstrings;
  let matchingStringIndex = undefined;

  for (key in mLstrings) {
    let stringValues = Object.values(mLstrings[key]);
    if (stringValues.includes(stringToBeResolved)) {
      matchingStringIndex = mLstrings[key];
      break;
    }
  }

  if (matchingStringIndex) {
    if (matchingStringIndex[mlrLangInUse] != '')
      return matchingStringIndex[mlrLangInUse];
    else
      return stringToBeResolved;
  } else {
    return stringToBeResolved;
  }
}

(function ($) {
  $(function () {
    mlr({
      dropID: "mbPOCControlsLangDrop",
      stringAttribute: "data-mlr-text",
      chosenLang: "English",//"Russian",
      mLstrings: MLstrings,
      countryCodes: true,
      countryCodeData: mlCodes,
    });
  });
})(jQuery);
