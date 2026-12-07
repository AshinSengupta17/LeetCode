/**
 * Definition for singly-linked list.
 * struct ListNode {
 *     int val;
 *     struct ListNode *next;
 * };
 */
struct ListNode* addTwoNumbers(struct ListNode* l1, struct ListNode* l2) {
    struct ListNode* dummyHead = (struct ListNode*)malloc(sizeof(struct ListNode));
    dummyHead->val = -1;
    dummyHead->next = NULL;
    
    struct ListNode* current = dummyHead;
    struct ListNode* t1 = l1;
    struct ListNode* t2 = l2;
    int carry = 0;

    while (t1 != NULL || t2 != NULL || carry) {
        int sum = carry;
        
        if (t1 != NULL) {
            sum += t1->val;
            t1 = t1->next;
        }
        
        if (t2 != NULL) {
            sum += t2->val;
            t2 = t2->next;
        }
        
        carry = sum / 10;
        
        struct ListNode* newNode = (struct ListNode*)malloc(sizeof(struct ListNode));
        newNode->val = sum % 10;
        newNode->next = NULL;
        
        current->next = newNode;
        current = current->next;
    }

    struct ListNode* result = dummyHead->next;
    free(dummyHead); 
    return result;
}
