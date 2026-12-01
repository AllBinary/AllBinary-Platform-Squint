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
;; package org.allbinary.business.user

(ns UserDomNode (:require-macros [JR]))

(JR/register 'UserDomNode nil '[DomNodeInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :dataMappingInterface nil)
  this)

    
(defn jinit_1 [this p_dataMappingInterface]
  (let [ l_dataMappingInterface (volatile! p_dataMappingInterface)]
    nil (jinitfields this)
        (JR/fset this :dataMappingInterface @l_dataMappingInterface))
  this)

(defn jnew_1 [p_dataMappingInterface ]
  (let [o (JR/alloc 'UserDomNode)] (jinit_1 o p_dataMappingInterface) o))

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_EMPTY_STRING (volatile! nil) l_hashMap (volatile! nil)]
        (vreset! l_EMPTY_STRING (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))
        (vreset! l_hashMap (JR/invoke (JR/fget this :dataMappingInterface) :jm_toHashMap_0))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :LASTMODIFIED) @l_EMPTY_STRING)
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :ENCRYPTION) @l_EMPTY_STRING)
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'UserData "PASSWORD") @l_EMPTY_STRING)
        (JR/scall 'ModDomHelper :jm_createNameValueNodes_3 @l_document (JR/sget 'UserData "NAME") @l_hashMap)))
(JR/signature 'UserDomNode :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)

    
(defn jm_toXmlDoc_0 [this]
  (let []
        nil))

    
(defn jm_view_0 [this]
  (let []
        nil))



