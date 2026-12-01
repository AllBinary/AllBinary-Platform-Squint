;;
;; AllBinary Open License Version 1
;; Copyright (c) 2011 AllBinary
;; 
;; By agreeing to this license you and any business entity you represent are
;; legally bound to the AllBinary Open License Version 1 legal agreement.
;; 
;; You may obtain the AllBinary Open License Version 1 legal agreement from
;; AllBinary or the root directory of AllBinary's AllBinary Platform repository.
;; 
;; Created By: Travis Berthelot
;;  
;; Generated Code Do Not Modify
;; package org.allbinary.business.user.commerce.inventory.basket

(ns Basket (:require-macros [JR]))

(JR/register 'Basket nil '[BasketInterface java.io.Serializable])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :items nil)
    (JR/fset this :items (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'Basket)] (jinit_0 o) o))

    
(defn jm_addItem_2 [this p_id p_num]
  (let [ l_id (volatile! p_id) l_num (volatile! p_num) l_oldNumStr (volatile! nil) l_oldNumInt (volatile! nil) l_numInt (volatile! nil) l_newNumInt (volatile! nil)]
        (if (JR/invoke (JR/fget this :items) :jm_containsKey_1 @l_id)
            (do
            (vreset! l_oldNumStr (JR/new-string (JR/invoke (JR/fget this :items) :jm_get_1 @l_id)))
            (vreset! l_oldNumInt (JR/s @l_oldNumStr))
            (vreset! l_numInt (JR/s @l_num))
            (vreset! l_newNumInt (long (int (JR/unchecked-add (JR/invoke @l_oldNumInt :jm_intValue_0) (JR/invoke @l_numInt :jm_intValue_0)))))
            (JR/invoke (JR/fget this :items) :jm_put_2 @l_id (JR/to-string-of @l_newNumInt)))
            (do
            (JR/invoke (JR/fget this :items) :jm_put_2 @l_id @l_num)))))
(JR/signature 'Basket :jm_addItem_2 "Ljava/lang/String;Ljava/lang/String;" 'jm_addItem_2)

    
(defn jm_removeItem_1 [this p_id]
  (let [ l_id (volatile! p_id)]
        (JR/invoke (JR/fget this :items) :jm_remove_1 @l_id)))
(JR/signature 'Basket :jm_removeItem_1 "Ljava/lang/String;" 'jm_removeItem_1)

    
(defn jm_adjustItem_2 [this p_id p_num]
  (let [ l_id (volatile! p_id) l_num (volatile! p_num)]
        (if (> (JR/invoke (JR/s @l_num) :jm_intValue_0) 0)
            (do
            (JR/invoke (JR/fget this :items) :jm_put_2 @l_id @l_num))
            (do
            (JR/invoke (JR/fget this :items) :jm_remove_1 @l_id)))))
(JR/signature 'Basket :jm_adjustItem_2 "Ljava/lang/String;Ljava/lang/String;" 'jm_adjustItem_2)

    
(defn jm_getTotalWeight_0 [this]
  (let [ l_itemsAndNumberInBasket (volatile! nil) l_totalWeight (volatile! nil) l_items (volatile! nil) l_product (volatile! nil) l_weightFloat (volatile! nil) l_itemArray (volatile! nil) l_size (volatile! nil) l_index (volatile! nil)]
        (vreset! l_itemsAndNumberInBasket (JR/invoke this :jm_getItems_0))
        (vreset! l_totalWeight (Money/jnew_0))
        (if (> (JR/invoke @l_itemsAndNumberInBasket :jm_size_0) 0)
            (do
            (vreset! l_items (JR/invoke @l_itemsAndNumberInBasket :jm_keySet_0))
            (vreset! l_product nil)
            (vreset! l_weightFloat nil)
            (vreset! l_itemArray (JR/invoke @l_items :jm_toArray_0))
            (vreset! l_size (JR/alen @l_itemArray))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                (vreset! l_product (JR/new-string (JR/aget* @l_itemArray @l_index)))
                (vreset! l_weightFloat (double (JR/invoke (InventoryEntity/jnew_0) :jm_getWeight_1 @l_product)))
                (vreset! l_weightFloat (double (* (JR/invoke (JR/invoke this :jm_getNumberOf_1 @l_product) :jm_floatValue_0) (JR/invoke @l_weightFloat :jm_floatValue_0))))
                (JR/invoke @l_totalWeight :jm_add_1 (JR/to-string-of @l_weightFloat))))))
        (JR/to-string-of @l_totalWeight)))

    
(defn jm_getNumberOfItems_0 [this]
  (let []
        (long (JR/invoke (JR/fget this :items) :jm_size_0))))

    
(defn jm_getIds_0 [this]
  (let [ l_set (volatile! nil)]
        (vreset! l_set (JR/invoke (JR/fget this :items) :jm_keySet_0))
        @l_set))

    
(defn jm_getItems_0 [this]
  (let []
        (JR/fget this :items)))

    
(defn jm_getNumberOf_1 [this p_product]
  (let [ l_product (volatile! p_product) l_numStr (volatile! nil)]
        (vreset! l_numStr (JR/invoke (JR/fget this :items) :jm_get_1 @l_product))
        (JR/s @l_numStr)))
(JR/signature 'Basket :jm_getNumberOf_1 "Ljava/lang/String;" 'jm_getNumberOf_1)

    
(defn jm_getSubTotal_0 [this]
  (let [ l_itemsAndNumberInBasket (volatile! nil) l_subTotal (volatile! nil) l_items (volatile! nil) l_inventoryEntityFactory (volatile! nil) l_inventoryEntity (volatile! nil) l_itemArray (volatile! nil) l_size (volatile! nil) l_product (volatile! nil) l_itemInterface (volatile! nil) l_productTotal (volatile! nil) l_index (volatile! nil)]
        (vreset! l_itemsAndNumberInBasket (JR/invoke this :jm_getItems_0))
        (vreset! l_subTotal (Money/jnew_0))
        (if (> (JR/invoke @l_itemsAndNumberInBasket :jm_size_0) 0)
            (do
            (vreset! l_items (JR/invoke @l_itemsAndNumberInBasket :jm_keySet_0))
            (vreset! l_inventoryEntityFactory (JR/scall 'InventoryEntityFactory :jm_getInstance_0))
            (vreset! l_inventoryEntity (JR/invoke @l_inventoryEntityFactory :jm_getInventoryEntityInstance_0))
            (vreset! l_itemArray (JR/invoke @l_items :jm_toArray_0))
            (vreset! l_size (JR/alen @l_itemArray))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                (vreset! l_product (JR/new-string (JR/aget* @l_itemArray @l_index)))
                (vreset! l_itemInterface (JR/invoke @l_inventoryEntity :jm_getItem_1 @l_product))
                (vreset! l_productTotal (JR/invoke @l_itemInterface :jm_getPrice_0))
                (JR/invoke @l_productTotal :jm_multiply_1 (JR/invoke (JR/invoke this :jm_getNumberOf_1 @l_product) :jm_intValue_0))
                (JR/invoke @l_subTotal :jm_add_1 (JR/to-string-of @l_productTotal))))))
        @l_subTotal))



