package com.pitchdesk.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.pitchdesk.entity.Proposal;
import com.pitchdesk.service.ProposalService;

@RestController
@RequestMapping("/api/proposals")
@CrossOrigin(origins = "*")
public class ProposalController {

    private final ProposalService service;

    public ProposalController(ProposalService service) {
        this.service = service;
    }

    // Create proposal
    @PostMapping
    public Proposal createProposal(@RequestBody Proposal proposal) {
        return service.createProposal(proposal);
    }

    // Get all proposals
    @GetMapping
    public List<Proposal> getAllProposals() {
        return service.getAllProposals();
    }

    // Get proposal by ID
    @GetMapping("/{id}")
    public Proposal getProposalById(@PathVariable Long id) {
        return service.getProposalById(id);
    }

    // Update proposal
    @PutMapping("/{id}")
    public Proposal updateProposal(
            @PathVariable Long id,
            @RequestBody Proposal proposal) {
        return service.updateProposal(id, proposal);
    }

    // Delete proposal
    @DeleteMapping("/{id}")
    public String deleteProposal(@PathVariable Long id) {
        service.deleteProposal(id);
        return "Proposal deleted successfully";
    }
}
