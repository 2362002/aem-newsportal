package com.yamuna.newsportal.core.workflows;

import org.osgi.service.component.annotations.Component;
import com.adobe.granite.workflow.exec.ParticipantStepChooser;
import com.adobe.granite.workflow.exec.WorkItem;
import com.adobe.granite.workflow.WorkflowSession;
import com.adobe.granite.workflow.metadata.MetaDataMap;

@Component(
    service = ParticipantStepChooser.class,
    property = {
        "chooser.label=Custom Dynamic Participant Chooser"
    }
)

public class DynamicParticipantChooser implements ParticipantStepChooser{

    @Override
    public String getParticipant(WorkItem workItem, WorkflowSession workflowSession, MetaDataMap metaDataMap) {

        // Get payload path
        String payloadPath = workItem.getWorkflowData().getPayload().toString();

        // Extract only page name
        String pageName = payloadPath.substring(payloadPath.lastIndexOf("/") + 1);
        
        if (pageName.contains("news")) {
            return "administrators";
        } else {
            return "workflow-users";
        }
    }
}
