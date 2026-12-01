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
;; package org.allbinary.business.user.commerce.inventory.item

(ns ItemView (:require-macros [JR]))

(JR/register 'ItemView nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :itemInterface nil)
  (JR/fdefault this :vector nil)
  this)

    
(defn jinit_2 [this p_itemInterface p_vector]
  (let [ l_itemInterface (volatile! p_itemInterface) l_vector (volatile! p_vector)]
    nil (jinitfields this)
        (JR/fset this :itemInterface @l_itemInterface)
        (JR/fset this :vector @l_vector))
  this)

(defn jnew_2 [p_itemInterface p_vector ]
  (let [o (JR/alloc 'ItemView)] (jinit_2 o p_itemInterface p_vector) o))

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_hashMap (volatile! nil) l_keySet (volatile! nil) l_node (volatile! nil) l_basicItemView (volatile! nil) l_stringUtil (volatile! nil) l_nameArray (volatile! nil) l_size (volatile! nil) l_name (volatile! nil) l_value (volatile! nil) l_index (volatile! nil) l_shippingAddressNode (volatile! nil)]
        (vreset! l_hashMap (JR/invoke (JR/fget this :itemInterface) :jm_toHashMap_0))
        (vreset! l_keySet (JR/invoke @l_hashMap :jm_keySet_0))
        (vreset! l_node (JR/invoke @l_document :jm_createElement_1 (JR/sget 'ItemData "ITEM")))
        (vreset! l_basicItemView (BasicItemView/jnew_2 (JR/fget this :itemInterface) (JR/fget this :vector)))
        (JR/invoke @l_node :jm_appendChild_1 (JR/invoke @l_basicItemView :jm_toXmlNode_1 @l_document))
        (vreset! l_stringUtil (JR/scall 'StringUtil :jm_getInstance_0))
        (vreset! l_nameArray (JR/invoke @l_keySet :jm_toArray_0))
        (vreset! l_size (JR/alen @l_nameArray))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_name (JR/aget* @l_nameArray @l_index))
            (vreset! l_value (JR/invoke @l_hashMap :jm_get_1 @l_name))
            (vreset! l_value (JR/invoke @l_stringUtil :jm_getNonNull_1 @l_value))
            (JR/invoke @l_node :jm_appendChild_1 (JR/scall 'ModDomHelper :jm_createNameValueNodes_3 @l_document @l_name @l_value))))
        (vreset! l_shippingAddressNode (JR/invoke @l_document :jm_createElement_1 (JR/sget 'StreetAddressData "NAME")))
        (JR/invoke @l_shippingAddressNode :jm_appendChild_1 (JR/invoke (JR/invoke (JR/fget this :itemInterface) :jm_getShippingAddress_0) :jm_toXmlNode_1 @l_document))
        @l_node))
(JR/signature 'ItemView :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)



