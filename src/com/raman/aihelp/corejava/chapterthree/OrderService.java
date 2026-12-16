package com.raman.aihelp.corejava.chapterthree;

import java.util.Objects;

public class OrderService {

    static class OrderSnapshot {

        long orderId;
        int quantity;
        String status;

        OrderSnapshot(
                long orderId,
                int quantity,
                String status) {

            // TODO 1: Initialize fields
            this.orderId = orderId;
            this.quantity = quantity;
            this.status = status;
        }
    }

    public static boolean isUnchanged(
            OrderSnapshot existing,
            OrderSnapshot incoming) {

        // TODO 2:
        // Reject null snapshots.
        if(existing == null || incoming == null){
            return false;
        }

        // TODO 3:
        // Ensure they represent the same order.
        if (existing.orderId != incoming.orderId) {
            return false;
        }
        // TODO 4:
        // Compare quantity.
        if (existing.quantity != incoming.quantity) {
            return false;
        }
        // TODO 5:
        // Compare status safely.
        return Objects.equals(existing.status, incoming.status);
    }

    public static void main(String[] args) {

        OrderSnapshot existing =
                new OrderSnapshot(101, 2, "CREATED");

        OrderSnapshot incoming =
                new OrderSnapshot(102, 2, "CREATED");
       OrderSnapshot e1 = null;
       OrderSnapshot e2 = null;
        // TODO 6:
        // Verify the result against your prediction.
        System.out.println(OrderService.isUnchanged(e1,e2));
    }
}

