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
;; package org.allbinary.business.time.created

(ns TimeCreatedView (:require-macros [JR]))

(JR/register 'TimeCreatedView nil '[DomNodeInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :timeCreated nil)
  this)

    
(defn jinit_1_oLorg_allbinary_business_time_created_TimeCreated_ [this p_timeCreated]
  (let [ l_timeCreated (volatile! p_timeCreated)]
    nil (jinitfields this)
        (JR/invoke this :jm_setTimeCreated_1 @l_timeCreated))
  this)

(declare jinit_1_oLorg_allbinary_business_time_created_TimeCreated_ jinit_1_oLorg_w3c_dom_Node_)
(defn jinit_1 [& jargs]
  (JR/overload "jinit_1" [["Lorg/allbinary/business/time/created/TimeCreated;" jinit_1_oLorg_allbinary_business_time_created_TimeCreated_]["Lorg/w3c/dom/Node;" jinit_1_oLorg_w3c_dom_Node_]] (rest jargs) jargs))

(defn jnew_1 [p_timeCreated ]
  (let [o (JR/alloc 'TimeCreatedView)] (jinit_1 o p_timeCreated) o))

    
(defn jinit_1_oLorg_w3c_dom_Node_ [this p_node]
  (let [ l_node (volatile! p_node)]
    nil (jinitfields this)
        (JR/invoke this :jm_setTimeCreated_1 (TimeCreated/jnew_1 (JR/scall 'DomNodeHelper :jm_getTextNodeValue_1 @l_node))))
  this)

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document)]
        (JR/scall 'ModDomHelper :jm_createTextNode_3 @l_document (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :TIMECREATED) (JR/to-string-of (JR/invoke this :jm_getTimeCreated_0)))))
(JR/signature 'TimeCreatedView :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)

    
(defn jm_getTimeCreated_0 [this]
  (let []
        (JR/fget this :timeCreated)))

    
(defn jm_setTimeCreated_1 [this p_timeCreated]
  (let [ l_timeCreated (volatile! p_timeCreated)]
        (JR/fset this :timeCreated @l_timeCreated)))
(JR/signature 'TimeCreatedView :jm_setTimeCreated_1 "Lorg/allbinary/business/time/created/TimeCreated;" 'jm_setTimeCreated_1)



