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
;; package org.allbinary.logic.visual.theme

(ns ThemesValidation (:require-macros [JR]))

(JR/register 'ThemesValidation 'Validation '[DomNodeInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :themeVector nil)
  this)

    
(defn jinit_0 [this]
  (let []
    (Validation/jinit_0 this) (jinitfields this)
        (JR/fset this :themeVector (BasicArrayListD/jnew_0)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'ThemesValidation)] (jinit_0 o) o))

    
(defn jinit_1_oLorg_w3c_dom_Node_ [this p_node]
  (let [ l_node (volatile! p_node)]
    (Validation/jinit_0 this) (jinitfields this)
        nil)
  this)

(declare jinit_1_oLorg_w3c_dom_Node_ jinit_1_oLjava_util_HashMap_)
(defn jinit_1 [& jargs]
  (JR/overload "jinit_1" [["Lorg/w3c/dom/Node;" jinit_1_oLorg_w3c_dom_Node_]["Ljava/util/HashMap;" jinit_1_oLjava_util_HashMap_]] (rest jargs) jargs))

(defn jnew_1 [p_node ]
  (let [o (JR/alloc 'ThemesValidation)] (jinit_1 o p_node) o))

    
(defn jinit_1_oLjava_util_HashMap_ [this p_hashMap]
  (let [ l_hashMap (volatile! p_hashMap)]
    (Validation/jinit_0 this) (jinitfields this)
        nil)
  this)

    
(defn jm_isValid_0 [this]
  (let []
        true))

    
(defn jm_validationInfo_0 [this]
  (let []
        nil))

    
(defn jm_toValidationInfoDoc_0 [this]
  (let []
        nil))

    
(defn jm_toValidationInfoNode_1 [this p_document]
  (let [ l_document (volatile! p_document)]
        nil))
(JR/signature 'ThemesValidation :jm_toValidationInfoNode_1 "Lorg/w3c/dom/Document;" 'jm_toValidationInfoNode_1)

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_node (volatile! nil) l_size (volatile! nil) l_themeDomNodeInterface (volatile! nil) l_i (volatile! nil)]
        (vreset! l_node (JR/invoke @l_document :jm_createElement_1 (JR/fget (JR/scall 'ThemesData :jm_getInstance_0) :NAME)))
        (vreset! l_size (JR/invoke (JR/fget this :themeVector) :jm_size_0))
        (do (vreset! l_i 0)
            (JR/jfor false false (< @l_i @l_size) (do (JR/vinc l_i 1 :int false))
            (vreset! l_themeDomNodeInterface (JR/invoke (JR/fget this :themeVector) :jm_get_1 @l_i))
            (JR/invoke @l_node :jm_appendChild_1 (JR/invoke @l_themeDomNodeInterface :jm_toXmlNode_1 @l_document))))
        @l_node))
(JR/signature 'ThemesValidation :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)



