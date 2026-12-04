package tavern.service;

/** [Mediator: Colleague] участник, который общается с остальными только через посредника. */
public abstract class ServiceColleague {
    protected ServiceMediator mediator;

    public void setMediator(ServiceMediator mediator) {
        this.mediator = mediator;
    }
}
