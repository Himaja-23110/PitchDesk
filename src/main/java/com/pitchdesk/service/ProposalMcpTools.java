package com.pitchdesk.service;

import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Component;

import com.pitchdesk.entity.Proposal;

@Component
public class ProposalMcpTools {

    private final ProposalService proposalService;

    public ProposalMcpTools(ProposalService proposalService) {
        this.proposalService = proposalService;
    }

    @McpTool(
        name = "create_proposal",
        description = "Create and save a new client proposal in PitchDesk"
    )
    public Proposal createProposal(

        @McpToolParam(description = "Client or company name")
        String clientName,

        @McpToolParam(description = "Project title")
        String projectTitle,

        @McpToolParam(description = "Project description")
        String description,

        @McpToolParam(description = "Project budget")
        double budget,

        @McpToolParam(description = "Delivery time in days")
        int deliveryDays

    ) {

        Proposal proposal = new Proposal();

        proposal.setClientName(clientName);
        proposal.setProjectTitle(projectTitle);
        proposal.setDescription(description);
        proposal.setBudget(budget);
        proposal.setDeliveryDays(deliveryDays);

        return proposalService.createProposal(proposal);
    }
}
