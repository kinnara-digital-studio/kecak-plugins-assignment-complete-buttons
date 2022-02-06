

<#if element.properties.readonly! != 'true'>
    <#list options as option>
        <div class="form-cell" ${elementMetaData}>
            <#if (option.confirmationMessage!'') != '' >
                <label style="padding-bottom: 10px;">
                    <button id="${elementParamName}_${option.value}" type="button" class="${option.classStyle!}" grouping="${option.grouping!?html}" data-toggle="modal" data-target="#${element.properties.elementUniqueKey!}${elementParamName}_${option.value!}_modal">
                        ${option.label!}
                    </button>
                </label>

                <div class="modal fade" id="${element.properties.elementUniqueKey!}${elementParamName}_${option.value!}_modal" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
                    <div class="modal-dialog">
                        <div class="modal-content">
                            <div class="modal-header">
                                Confirmation
                            </div>

                            <div class="modal-body">
                                ${option.confirmationMessage!}
                            </div>

                            <div class="modal-footer">
                                <button id="${element.properties.elementUniqueKey!}${elementParamName}_${option.value!}_cancel" name="${elementParamName}_cancel" type="button" class="btn btn-default" data-dismiss="modal">Cancel</button>
                                <button id="${element.properties.elementUniqueKey!}${elementParamName}_${option.value!}_confirm" name="${elementParamName}" type="submit" value="${option.value!}" class="form-button btn btn-danger btn-ok">Confirm</button>
                            </div>
                        </div>
                    </div>
                </div>
                <script>
                    $(document).ready(function() {
                        $("#${element.properties.elementUniqueKey!}${elementParamName}_${option.value!}_cancel")
                            .on('click',function() {
                                setTimeout($.unblockUI, 0);
                            });
                    });
                </script>
            <#else>
                <label style="padding-bottom: 10px;">
                    <button id="${elementParamName}_${option.value}" name="${elementParamName}" class="form-button ${option.classStyle!}" type="submit" value="${option.value!}" grouping="${option.grouping!?html}">
                        ${option.label!}
                    </button>
                </label>
            </#if>
        </div>
    </#list>
</#if>