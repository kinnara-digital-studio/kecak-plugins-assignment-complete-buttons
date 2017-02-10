<div class="form-cell" ${elementMetaData}>
	<label class="label">${element.properties.label} <span class="form-cell-validator">${decoration}</span><#if error??> <span class="form-error-message">${error}</span></#if></label>
    <div class="form-cell-value" id="${elementParamName!}${element.properties.elementUniqueKey!}">
    <#list element.properties.options as option>
    <#if (element.properties.readonly! != 'true' && element.properties.readonlyLabel! != 'true') >
    	<label>
    		<button id="${elementParamName}" name="${elementParamName}" type="submit" value="${option.value!}" grouping="${option.grouping!?html}">${option.label!}</button>
    	</label>
    </#if>
    </#list>
    </div>
    


    <script>
	    $(document).ready( function(){
	        $("input#assignmentComplete").hide();
	        
	    <#if (element.properties.controlField?? && element.properties.controlField! != "")>
	    	var target = this;
	    	
	    	$('body').off("change", '[name="${element.properties.controlField}"]', showHide);
	    	$('body').on("change", '[name="${element.properties.controlField}"]', showHide);
	        showHide();
	        
	        function showHide() {
	        	var controlValues = getValues("${element.properties.controlField}");
		    	$(target).find("button").each(function(){
		                var option = $(this);
		                var label = $(option).parent();
		                if ($(option).attr("grouping") == "" || $.inArray($(option).attr("grouping"), controlValues) > -1) {
		                    $(label).show();
		                } else {
		                    $(label).hide();
		                }
		            });
	        };
	        
	       	function getValues(name) {
		        //get enabled input field oni
		        var el = $('[name='+name+']').filter("input[type=hidden]:not([disabled=true]), :enabled, [disabled=false]");
		        var values = new Array();
		        
		        if ($(el).is("select")) {
		            el = $(el).find("option:selected");
		        } else if ($(el).is("input[type=checkbox], input[type=radio]")) {
		            el = $(el).filter(":checked");
		        } 
		        
		        $(el).each(function() {
		            values.push($(this).val());
		        });
		        
		        return values;
	    	}
    	</#if>
	    });
    </script>
</div>