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
;; package org.allbinary.logic.communication.smtp.configuration.server

(ns EmailServerConfigurationView (:require-macros [JR]))

(JR/register 'EmailServerConfigurationView nil '[DomNodeInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :emailServerConfigurationInterface nil)
  this)

    
(defn jinit_1_oLorg_w3c_dom_Node_ [this p_node]
  (let [ l_node (volatile! p_node) l_childNodeList (volatile! nil) l_server (volatile! nil) l_accountName (volatile! nil) l_password (volatile! nil)]
    nil (jinitfields this)
        (vreset! l_childNodeList (JR/invoke @l_node :jm_getChildNodes_0))
        (vreset! l_server (JR/scall 'DomNodeHelper :jm_getTextNodeValue_2 (JR/sget 'EmailServerConfigurationData "SERVER") @l_childNodeList))
        (vreset! l_accountName (JR/scall 'DomNodeHelper :jm_getTextNodeValue_2 (JR/sget 'EmailServerConfigurationData "ACCOUNT") @l_childNodeList))
        (vreset! l_password (JR/scall 'DomNodeHelper :jm_getTextNodeValue_2 (JR/sget 'EmailServerConfigurationData "PASSWORD") @l_childNodeList))
        (JR/fset this :emailServerConfigurationInterface (EmailServerConfiguration/jnew_3 @l_accountName @l_password @l_server)))
  this)

(declare jinit_1_oLorg_w3c_dom_Node_ jinit_1_oLorg_allbinary_logic_communication_smtp_configuration_server_EmailServerConfigurationInterface_)
(defn jinit_1 [& jargs]
  (JR/overload "jinit_1" [["Lorg/w3c/dom/Node;" jinit_1_oLorg_w3c_dom_Node_]["Lorg/allbinary/logic/communication/smtp/configuration/server/EmailServerConfigurationInterface;" jinit_1_oLorg_allbinary_logic_communication_smtp_configuration_server_EmailServerConfigurationInterface_]] (rest jargs) jargs))

(defn jnew_1 [p_node ]
  (let [o (JR/alloc 'EmailServerConfigurationView)] (jinit_1 o p_node) o))

    
(defn jinit_1_oLorg_allbinary_logic_communication_smtp_configuration_server_EmailServerConfigurationInterface_ [this p_emailServerConfigurationInterface]
  (let [ l_emailServerConfigurationInterface (volatile! p_emailServerConfigurationInterface)]
    nil (jinitfields this)
        (JR/fset this :emailServerConfigurationInterface @l_emailServerConfigurationInterface))
  this)

    
(defn jm_getEmailConfigurationInterface_0 [this]
  (let []
        (JR/fget this :emailServerConfigurationInterface)))

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_emailConfigurationMapping (volatile! nil) l_hashMap (volatile! nil) l_node (volatile! nil)]
        (vreset! l_emailConfigurationMapping (EmailServerConfigurationMapping/jnew_1 (JR/fget this :emailServerConfigurationInterface)))
        (vreset! l_hashMap (JR/invoke @l_emailConfigurationMapping :jm_toHashMap_0))
        (vreset! l_node (JR/scall 'ModDomHelper :jm_createNodeWithValueNodes_3 @l_document (JR/sget 'EmailServerConfigurationData "NAME") @l_hashMap))
        @l_node))
(JR/signature 'EmailServerConfigurationView :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)



