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

(ns BasketReview (:require-macros [JR]))

(JR/register 'BasketReview nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :items nil)
    (JR/fset this :items (BasicArrayListD/jnew_0))
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'BasketReview)] (jinit_0 o) o))

    
(defn jm_isValid_0 [this]
  (let []
        true))

    
(defn jm_addItem_1 [this p_item]
  (let [ l_item (volatile! p_item)]
        (JR/invoke (JR/fget this :items) :jm_add_1 @l_item)))
(JR/signature 'BasketReview :jm_addItem_1 "Lorg/allbinary/business/user/commerce/inventory/item/Item;" 'jm_addItem_1)

    
(defn jm_getItems_0 [this]
  (let []
        (JR/fget this :items)))

    
(defn jm_removeItem_1 [this p_id]
  (let [ l_id (volatile! p_id) l_itemArray (volatile! nil) l_size (volatile! nil) l_item (volatile! nil) l_index (volatile! nil)]
        (vreset! l_itemArray (JR/invoke (JR/fget this :items) :jm_toArray_0))
        (vreset! l_size (JR/alen @l_itemArray))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_item (JR/aget* @l_itemArray @l_index))
            (if (== (JR/invoke (JR/invoke @l_item :jm_getId_0) :jm_compareTo_1 @l_id) 0)
                (do
                (JR/invoke (JR/fget this :items) :jm_remove_1 @l_item)))))))
(JR/signature 'BasketReview :jm_removeItem_1 "Ljava/lang/String;" 'jm_removeItem_1)

    
(defn jm_adjustItem_2 [this p_id p_num]
  (let [ l_id (volatile! p_id) l_num (volatile! p_num) l_itemArray (volatile! nil) l_size (volatile! nil) l_item (volatile! nil) l_index (volatile! nil)]
        (vreset! l_itemArray (JR/invoke (JR/fget this :items) :jm_toArray_0))
        (vreset! l_size (JR/alen @l_itemArray))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_item (JR/aget* @l_itemArray @l_index))
            (if (== (JR/invoke (JR/invoke @l_item :jm_getId_0) :jm_compareTo_1 @l_id) 0)
                (do
                (JR/invoke @l_item :jm_setNumber_1 @l_num)))))))
(JR/signature 'BasketReview :jm_adjustItem_2 "Ljava/lang/String;Ljava/lang/String;" 'jm_adjustItem_2)

    
(defn jm_getTotalWeight_0 [this]
  (let [ l_weightFloat (volatile! nil) l_itemArray (volatile! nil) l_size (volatile! nil) l_item (volatile! nil) l_index (volatile! nil)]
        (vreset! l_weightFloat 0.0)
        (vreset! l_itemArray (JR/invoke (JR/fget this :items) :jm_toArray_0))
        (vreset! l_size (JR/alen @l_itemArray))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_item (JR/aget* @l_itemArray @l_index))
            (vreset! l_weightFloat (JR/add @l_weightFloat (JR/invoke (double (JR/invoke @l_item :jm_getWeight_0)) :jm_floatValue_0)))))
        (JR/to-string-of (double @l_weightFloat))))

    
(defn jm_getNumberOfItems_0 [this]
  (let []
        (long (JR/invoke (JR/fget this :items) :jm_size_0))))

    
(defn jm_getIds_0 [this]
  (let [ l_idSet (volatile! nil) l_itemArray (volatile! nil) l_size (volatile! nil) l_item (volatile! nil) l_index (volatile! nil)]
        (vreset! l_idSet (JR/jvm-new java.util.HashSet))
        (vreset! l_itemArray (JR/invoke (JR/fget this :items) :jm_toArray_0))
        (vreset! l_size (JR/alen @l_itemArray))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_item (JR/aget* @l_itemArray @l_index))
            (JR/invoke @l_idSet :jm_add_1 (JR/invoke @l_item :jm_getId_0))))
        @l_idSet))

    
(defn jm_getNumberOf_1 [this p_id]
  (let [ l_id (volatile! p_id) l_itemArray (volatile! nil) l_size (volatile! nil) l_item (volatile! nil) l_index (volatile! nil)](JR/method
        (vreset! l_itemArray (JR/invoke (JR/fget this :items) :jm_toArray_0))
        (vreset! l_size (JR/alen @l_itemArray))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_item (JR/aget* @l_itemArray @l_index))
            (if (== (JR/invoke (JR/invoke @l_item :jm_getId_0) :jm_compareTo_1 @l_id) 0)
                (do
                (JR/jreturn (long (JR/invoke @l_item :jm_getNumber_0)))))))
        (long 0))))
(JR/signature 'BasketReview :jm_getNumberOf_1 "Ljava/lang/String;" 'jm_getNumberOf_1)

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_node (volatile! nil) l_itemArray (volatile! nil) l_size (volatile! nil) l_item (volatile! nil) l_index (volatile! nil)]
        (vreset! l_node (JR/invoke @l_document :jm_createElement_1 (JR/sget 'BasketData "BASKET")))
        (vreset! l_itemArray (JR/invoke (JR/fget this :items) :jm_toArray_0))
        (vreset! l_size (JR/alen @l_itemArray))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_item (JR/aget* @l_itemArray @l_index))
            (JR/invoke @l_node :jm_appendChild_1 (JR/invoke (ItemView/jnew_2 @l_item (BasicArrayListD/jnew_0)) :jm_toXmlNode_1 @l_document))))
        @l_node))
(JR/signature 'BasketReview :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)



