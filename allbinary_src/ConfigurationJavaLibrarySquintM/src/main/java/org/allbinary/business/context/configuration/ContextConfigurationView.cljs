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
;; package org.allbinary.business.context.configuration

(ns ContextConfigurationView (:require-macros [JR]))

(JR/register 'ContextConfigurationView nil '[DomNodeInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :contextConfigurationInterface nil)
  this)

    
(defn jinit_1_oLorg_w3c_dom_Node_ [this p_node]
  (let [ l_node (volatile! p_node) l_childNodeList (volatile! nil) l_emailConfigurationNode (volatile! nil) l_emailServerConfigurationView (volatile! nil)]
    nil (jinitfields this)
        (vreset! l_childNodeList (JR/invoke @l_node :jm_getChildNodes_0))
        (JR/fset this :contextConfigurationInterface (ContextConfiguration/jnew_0))
        (vreset! l_emailConfigurationNode (JR/scall 'DomSearchHelper :jm_getNode_2 (JR/sget 'EmailServerConfigurationData "NAME") @l_childNodeList))
        (vreset! l_emailServerConfigurationView (EmailServerConfigurationView/jnew_1 @l_emailConfigurationNode))
        (JR/invoke (JR/fget this :contextConfigurationInterface) :jm_setEmailServerConfigurationInterface_1 (JR/invoke @l_emailServerConfigurationView :jm_getEmailConfigurationInterface_0)))
  this)

(declare jinit_1_oLorg_w3c_dom_Node_ jinit_1_oLorg_allbinary_business_context_configuration_ContextConfigurationInterface_)
(defn jinit_1 [& jargs]
  (JR/overload "jinit_1" [["Lorg/w3c/dom/Node;" jinit_1_oLorg_w3c_dom_Node_]["Lorg/allbinary/business/context/configuration/ContextConfigurationInterface;" jinit_1_oLorg_allbinary_business_context_configuration_ContextConfigurationInterface_]] (rest jargs) jargs))

(defn jnew_1 [p_node ]
  (let [o (JR/alloc 'ContextConfigurationView)] (jinit_1 o p_node) o))

    
(defn jinit_1_oLorg_allbinary_business_context_configuration_ContextConfigurationInterface_ [this p_contextConfigurationInterface]
  (let [ l_contextConfigurationInterface (volatile! p_contextConfigurationInterface)]
    nil (jinitfields this)
        (JR/fset this :contextConfigurationInterface @l_contextConfigurationInterface))
  this)

    
(defn jm_getContextConfigurationInterface_0 [this]
  (let []
        (JR/fget this :contextConfigurationInterface)))

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_node (volatile! nil) l_emailServerConfigurationView (volatile! nil)]
        (vreset! l_node (JR/invoke @l_document :jm_createElement_1 (JR/fget (JR/scall 'ContextConfigurationData :jm_getInstance_0) :NAME)))
        (vreset! l_emailServerConfigurationView (EmailServerConfigurationView/jnew_1 (JR/invoke (JR/invoke this :jm_getContextConfigurationInterface_0) :jm_getEmailServerConfigurationInterface_0)))
        (JR/invoke @l_node :jm_appendChild_1 (JR/invoke @l_emailServerConfigurationView :jm_toXmlNode_1 @l_document))
        @l_node))
(JR/signature 'ContextConfigurationView :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)



