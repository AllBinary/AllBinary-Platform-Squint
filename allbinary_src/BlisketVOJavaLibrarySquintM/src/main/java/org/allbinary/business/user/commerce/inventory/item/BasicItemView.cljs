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

(ns BasicItemView (:require-macros [JR]))

(JR/register 'BasicItemView nil '[DomNodeInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :basicItemData nil)
  (JR/fdefault this :itemInterface nil)
  (JR/fdefault this :vector nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :basicItemData (JR/scall 'BasicItemData :jm_getInstance_0))
  this)

    
(defn jinit_2 [this p_itemInterface p_vector]
  (let [ l_itemInterface (volatile! p_itemInterface) l_vector (volatile! p_vector)]
    nil (jinitfields this)
        (JR/fset this :itemInterface @l_itemInterface)
        (JR/fset this :vector @l_vector))
  this)

(defn jnew_2 [p_itemInterface p_vector ]
  (let [o (JR/alloc 'BasicItemView)] (jinit_2 o p_itemInterface p_vector) o))

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_hashMap (volatile! nil) l_EMPTY_STRING (volatile! nil) l_stringUtil (volatile! nil) l_keySet (volatile! nil) l_node (volatile! nil) l_nameArray (volatile! nil) l_size2 (volatile! nil) l_name (volatile! nil) l_value (volatile! nil) l_index (volatile! nil) l_totalNode (volatile! nil) l_size (volatile! nil) l_domNodeInterface (volatile! nil) l_customNode (volatile! nil)]
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :PRODUCTSEARCHLOGGING))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this "toXmlNode")))
        (vreset! l_hashMap (JR/invoke (JR/fget this :itemInterface) :jm_toHashMap_0))
        (vreset! l_EMPTY_STRING (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget (JR/fget this :basicItemData) :IMAGE) @l_EMPTY_STRING)
        (vreset! l_stringUtil (JR/scall 'StringUtil :jm_getInstance_0))
        (vreset! l_keySet (JR/invoke @l_hashMap :jm_keySet_0))
        (vreset! l_node (JR/invoke @l_document :jm_createElement_1 (JR/fget (JR/fget this :basicItemData) :ITEM)))
        (vreset! l_nameArray (JR/invoke @l_keySet :jm_toArray_0))
        (vreset! l_size2 (JR/alen @l_nameArray))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size2) (do (JR/vinc l_index 1 :int false))
            (vreset! l_name (JR/aget* @l_nameArray @l_index))
            (vreset! l_value (JR/invoke @l_hashMap :jm_get_1 @l_name))
            (vreset! l_value (JR/invoke @l_stringUtil :jm_getNonNull_1 @l_value))
            (JR/invoke @l_node :jm_appendChild_1 (JR/scall 'ModDomHelper :jm_createNameValueNodes_3 @l_document @l_name @l_value))))
        (vreset! l_totalNode (JR/scall 'ModDomHelper :jm_createNameValueNodes_3 @l_document (JR/fget (JR/fget this :basicItemData) :TOTAL) (JR/to-string-of (JR/invoke (JR/fget this :itemInterface) :jm_getTotal_0))))
        (JR/invoke @l_node :jm_appendChild_1 @l_totalNode)
        (vreset! l_size (JR/invoke (JR/fget this :vector) :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_domNodeInterface (JR/invoke (JR/fget this :vector) :jm_get_1 @l_index))
            (vreset! l_customNode (JR/invoke @l_domNodeInterface :jm_toXmlNode_1 @l_document))
            (JR/invoke @l_node :jm_appendChild_1 @l_customNode)))
        @l_node))
(JR/signature 'BasicItemView :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)

    
(defn jm_toXmlDoc_0 [this]
  (let []
        nil))

    
(defn jm_view_0 [this]
  (let []
        nil))



