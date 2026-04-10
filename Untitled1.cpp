#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <time.h>

#define MAX_ITEMS 20

struct MenuItem {
    int id;
    char name[30];
    float price;
};

struct Order {
    int itemId;
    int quantity;
    float total;
};

void displayMenu(struct MenuItem menu[], int n) {
    printf("\n--------------- MENU ---------------\n");
    printf("No.   Item Name\t\t\tPrice (Rs)\n");
    printf("-------------------------------------\n");
    for(int i=0; i<n; i++) {
        printf("%-3d  %-25s %.2f\n", menu[i].id, menu[i].name, menu[i].price);
    }
    printf("-------------------------------------\n");
}

int main() {
    struct MenuItem menu[] = {
        {1, "Veg Fried Rice", 120.0},
        {2, "Chicken Fried Rice", 150.0},
        {3, "Paneer Butter Masala", 180.0},
        {4, "Chicken 65", 160.0},
        {5, "Veg Noodles", 110.0},
        {6, "Parotta (2pcs)", 40.0},
        {7, "Meals (Veg)", 100.0},
        {8, "Meals (Non-Veg)", 130.0},
        {9, "Ice Cream", 60.0},
        {10,"Fresh Lime Juice", 40.0}
    };

    int n = sizeof(menu)/sizeof(menu[0]);
    int choice;

    do {
        struct Order orderList[MAX_ITEMS];
        int orderCount, itemChoice, qty;
        float subtotal = 0.0, gst, grandTotal;

        char customerName[50];

        printf("\n==============================\n");
        printf("   BILLING & RECEIPT SYSTEM\n");
        printf("==============================\n");

        printf("\nEnter Customer Name: ");
        scanf(" %[^\n]", customerName);

        displayMenu(menu, n);

        printf("\nEnter number of different items: ");
        scanf("%d", &orderCount);

        if(orderCount > MAX_ITEMS || orderCount <= 0) {
            printf("Invalid number of items!\n");
            continue;
        }

        for(int i=0; i<orderCount; i++) {
            printf("\nEnter item number: ");
            scanf("%d", &itemChoice);

            if(itemChoice < 1 || itemChoice > n) {
                printf("Invalid item number!\n");
                i--;
                continue;
            }

            printf("Enter quantity: ");
            scanf("%d", &qty);

            if(qty <= 0) {
                printf("Invalid quantity!\n");
                i--;
                continue;
            }

            orderList[i].itemId = itemChoice;
            orderList[i].quantity = qty;
            orderList[i].total = menu[itemChoice-1].price * qty;

            subtotal += orderList[i].total;
        }

        gst = subtotal * 0.05;
        grandTotal = subtotal + gst;

        // Date & Time
        time_t t;
        time(&t);

        // Print Receipt
        printf("\n\n=========== RECEIPT ===========\n");
        printf("Customer: %s\n", customerName);
        printf("Date: %s", ctime(&t));

        printf("\n%-3s %-25s %-5s %-10s\n", "No", "Item", "Qty", "Amount");
        printf("------------------------------------------\n");

        for(int i=0; i<orderCount; i++) {
            int id = orderList[i].itemId - 1;
            printf("%-3d %-25s %-5d %-10.2f\n",
                   menu[id].id,
                   menu[id].name,
                   orderList[i].quantity,
                   orderList[i].total);
        }

        printf("------------------------------------------\n");
        printf("Subtotal:\t\t%.2f\n", subtotal);
        printf("GST (5%%):\t\t%.2f\n", gst);
        printf("Grand Total:\t\t%.2f\n", grandTotal);
        printf("------------------------------------------\n");
        printf("Thank you! Visit Again!\n");

        // Save to file
        FILE *fp = fopen("receipt.txt", "a");
        if(fp != NULL) {
            fprintf(fp, "\n==== RECEIPT ====\n");
            fprintf(fp, "Customer: %s\n", customerName);
            fprintf(fp, "Date: %s", ctime(&t));

            for(int i=0; i<orderCount; i++) {
                int id = orderList[i].itemId - 1;
                fprintf(fp, "%s x %d = %.2f\n",
                        menu[id].name,
                        orderList[i].quantity,
                        orderList[i].total);
            }

            fprintf(fp, "Subtotal: %.2f\nGST: %.2f\nTotal: %.2f\n",
                    subtotal, gst, grandTotal);
            fprintf(fp, "---------------------------\n");

            fclose(fp);
        } else {
            printf("Error saving file!\n");
        }

        printf("\nDo you want to continue? (1 = Yes / 0 = No): ");
        scanf("%d", &choice);

    } while(choice == 1);

    printf("\nProgram Ended.\n");

    return 0;
}