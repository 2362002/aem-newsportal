(function (document, $) {
    "use strict";

    $(document).on("foundation-contentloaded", function () {

        var checkbox = $("input[name='./enablePII']");
        var textfield = $("input[name='./cssClass']");

        function toggleField() {
            if (checkbox.length && textfield.length) {

                if (checkbox.is(":checked")) {
                    textfield.prop("disabled", false);
                } else {
                    textfield.prop("disabled", true);
                    textfield.val(""); // clear value
                }
            }
        }

        toggleField(); // on load

        checkbox.on("change", function () {
            toggleField();
        });
    });

})(document, Granite.$);