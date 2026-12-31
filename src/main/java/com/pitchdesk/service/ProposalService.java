package com.pitchdesk.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.pitchdesk.entity.Proposal;
import com.pitchdesk.repository.ProposalRepository;

@Service
public class ProposalService {

    private final ProposalRepository repository;

    public ProposalService(ProposalRepository repository) {
        this.repository = repository;
    }

    // Create proposal
    public Proposal createProposal(Proposal proposal) {
        proposal.setStatus("DRAFT");
        return repository.save(proposal);
    }

    // Get all proposals
    public List<Proposal> getAllProposals() {
        return repository.findAll();
    }

    // Get proposal by ID
    public Proposal getProposalById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Proposal not found: " + id));
    }

    // Update proposal
    public Proposal updateProposal(Long id, Proposal updatedProposal) {

        Proposal existing = getProposalById(id);

        existing.setClientName(updatedProposal.getClientName());
        existing.setProjectTitle(updatedProposal.getProjectTitle());
        existing.setDescription(updatedProposal.getDescription());
        existing.setBudget(updatedProposal.getBudget());
        existing.setDeliveryDays(updatedProposal.getDeliveryDays());

        return repository.save(existing);
    }

    // Delete proposal
    public void deleteProposal(Long id) {
        repository.deleteById(id);
    }
}
