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
;; package org.allbinary.business.time.modified

(ns TimeLastModifiedView (:require-macros [JR]))

(JR/register 'TimeLastModifiedView nil '[DomNodeInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :timeLastModified nil)
  this)

    
(defn jinit_1_oLorg_allbinary_business_time_modified_TimeLastModified_ [this p_timeLastModified]
  (let [ l_timeLastModified (volatile! p_timeLastModified)]
    nil (jinitfields this)
        (JR/invoke this :jm_setTimeLastModified_1 @l_timeLastModified))
  this)

(declare jinit_1_oLorg_allbinary_business_time_modified_TimeLastModified_ jinit_1_oLorg_w3c_dom_Node_)
(defn jinit_1 [& jargs]
  (JR/overload "jinit_1" [["Lorg/allbinary/business/time/modified/TimeLastModified;" jinit_1_oLorg_allbinary_business_time_modified_TimeLastModified_]["Lorg/w3c/dom/Node;" jinit_1_oLorg_w3c_dom_Node_]] (rest jargs) jargs))

(defn jnew_1 [p_timeLastModified ]
  (let [o (JR/alloc 'TimeLastModifiedView)] (jinit_1 o p_timeLastModified) o))

    
(defn jinit_1_oLorg_w3c_dom_Node_ [this p_node]
  (let [ l_node (volatile! p_node)]
    nil (jinitfields this)
        (JR/invoke this :jm_setTimeLastModified_1 (TimeLastModified/jnew_1 (JR/scall 'DomNodeHelper :jm_getTextNodeValue_1 @l_node))))
  this)

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document)]
        (JR/scall 'ModDomHelper :jm_createTextNode_3 @l_document (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :TIMECREATED) (JR/to-string-of (JR/invoke this :jm_getTimeLastModified_0)))))
(JR/signature 'TimeLastModifiedView :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)

    
(defn jm_getTimeLastModified_0 [this]
  (let []
        (JR/fget this :timeLastModified)))

    
(defn jm_setTimeLastModified_1 [this p_timeLastModified]
  (let [ l_timeLastModified (volatile! p_timeLastModified)]
        (JR/fset this :timeLastModified @l_timeLastModified)))
(JR/signature 'TimeLastModifiedView :jm_setTimeLastModified_1 "Lorg/allbinary/business/time/modified/TimeLastModified;" 'jm_setTimeLastModified_1)



