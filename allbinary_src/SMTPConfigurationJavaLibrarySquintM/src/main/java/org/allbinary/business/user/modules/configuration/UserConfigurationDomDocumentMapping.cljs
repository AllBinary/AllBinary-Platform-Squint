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
;; package org.allbinary.business.user.modules.configuration

(ns UserConfigurationDomDocumentMapping (:require-macros [JR]))

(JR/register 'UserConfigurationDomDocumentMapping nil '[DomDocumentMappingInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :userConfigurationInterface nil)
  this)

    
(defn jinit_1 [this p_userConfigurationInterface]
  (let [ l_userConfigurationInterface (volatile! p_userConfigurationInterface)]
    nil (jinitfields this)
        (JR/fset this :userConfigurationInterface @l_userConfigurationInterface))
  this)

(defn jnew_1 [p_userConfigurationInterface ]
  (let [o (JR/alloc 'UserConfigurationDomDocumentMapping)] (jinit_1 o p_userConfigurationInterface) o))

    
(defn jm_toXmlDoc_0 [this]
  (let [ l_document (volatile! nil) l_node (volatile! nil)]
        (vreset! l_document (JR/scall 'DomDocumentHelper :jm_create_0))
        (vreset! l_node (JR/invoke (UserConfigurationView/jnew_1 (JR/fget this :userConfigurationInterface)) :jm_toXmlNode_1 @l_document))
        (JR/invoke @l_document :jm_appendChild_1 @l_node)
        @l_document))

    
(defn jm_toDomDocumentString_0 [this]
  (let []
        (JR/scall 'XmlDocumentHelper :jm_toString_1 (JR/invoke this :jm_toXmlDoc_0))))



