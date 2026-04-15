package com.codurance.srp;

class TransactionRecorder {

    private final TransactionRepository transactionRepository;
    private final Clock clock;

    TransactionRecorder(TransactionRepository transactionRepository, Clock clock) {
        this.transactionRepository = transactionRepository;
        this.clock = clock;
    }

    void record(int amount) {
        transactionRepository.add(new Transaction(clock.today(), amount));
    }
}
