package com.yamuna.newsportal.core.workflows;

import org.osgi.service.component.annotations.Component;
import com.adobe.granite.workflow.exec.WorkflowProcess;
import com.adobe.granite.workflow.metadata.MetaDataMap;
import com.adobe.granite.workflow.WorkflowSession;
import com.adobe.granite.workflow.exec.WorkItem;


@Component(
    service = WorkflowProcess.class,
    property = {
        "process.label=Page Create Workflow Process"
    }
)
public class PageCreateWorkflowProcess implements WorkflowProcess {

    @Override
    public void execute(WorkItem item,WorkflowSession session, MetaDataMap args) {

        String payloadPath = item.getWorkflowData().getPayload().toString();

        System.out.println("Workflow Triggered for Page: " + payloadPath);
    }
}