package com.raman.aihelp.aiforsde.chapterone;

class Transaction {

    double amount;
    boolean unfamiliarDevice;
    boolean unfamiliarLocation;
    int recentTransactions;

    // TODO: Constructor

    public Transaction(double amount, boolean unfamiliarDevice, boolean unfamiliarLocation, int recentTransactions) {
        this.amount = amount;
        this.unfamiliarDevice = unfamiliarDevice;
        this.unfamiliarLocation = unfamiliarLocation;
        this.recentTransactions = recentTransactions;
    }
}

class FraudDecisionSystem {

    public int calculateRisk(Transaction txn) {

        int riskScore = 0;

        // TODO 1: Evaluate transaction amount
        if (txn.amount> 50000){
            riskScore+= 30;
        }
        // TODO 2: Evaluate device
        if (txn.unfamiliarDevice){
            riskScore+=25;
        }
        // TODO 3: Evaluate location
        if(txn.unfamiliarLocation){
            riskScore+=25;
        }
        // TODO 4: Evaluate transaction frequency
        if (txn.recentTransactions>5){
            riskScore+=20;
        }
        // TODO 5: Return risk score
        return riskScore;
    }

    public boolean requiresReview(Transaction txn) {

        // TODO: Make the decision
        if (calculateRisk(txn)>=50){
            return  true;
        }else {
            return false;
        }
    }

    static void main(String[] args) {
        FraudDecisionSystem f =new FraudDecisionSystem();
        Transaction t = new Transaction(10000,false,false,2);
        System.out.println(f.requiresReview(t));
    }
}

/*
- Who determined the risk weights?
  The algorithm applies the weights, but it does not determine them.

  Who decided that an unfamiliar device should contribute 25 points rather than 15 or 40?

  The human developer or domain expert.

  Human / Domain Expert
         │
         │ Defines rules and weights
         ▼
      Algorithm
         │
         │ Applies rules
         ▼
      Decision
  | Rule-based system                | Machine learning system |
  |        ---                       |      ---                |
  | Humans explicitly define weights | A learning algorithm can estimate weights from data |
  | Algorithm applies rules          | Model applies learned relationships |
  | Changes typically require manual intervention | Retraining can update learned relationships |
  Improved answer: The risk weights are manually determined by developers or domain experts and explicitly encoded into the algorithm
- Can this system learn from previously detected fraud?
  No, as we have predefined rules.
  Experiencing an event and learning from an event are two different things.

  A system can process millions of transactions without learning anything from them.
- What if criminals discover these rules?
  They will exploit the system after knowing the rules by performing against it.
- What if legitimate transactions are incorrectly flagged?
  It will be reviewed .

  Your answer describes what happens operationally. However, you should also identify the underlying prediction error and its business consequences.

  Suppose the system flags a genuine customer's transaction as suspicious.

  This is called a false positive.
  | Actual transaction | Flagged for review  | Not flagged |
  |      ---           |    ---              |      ---    |
  |     Fraudulent     | True Positive (TP)  | False Negative (FN) |
  |     Legitimate     | False Positive (FP) | True Negative (TN) |
- How could historical transaction data help improve this system?
  Historical transactions and their verified fraud outcomes can be used to train a model that learns relationships between transaction characteristics and fraud.
  Its predictive performance should then be evaluated on previously unseen transactions.
 */