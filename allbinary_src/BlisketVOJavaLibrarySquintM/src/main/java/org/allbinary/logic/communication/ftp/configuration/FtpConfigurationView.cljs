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
;; package org.allbinary.logic.communication.ftp.configuration

(ns FtpConfigurationView (:require-macros [JR]))

(JR/register 'FtpConfigurationView nil '[DomNodeInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :ftpConfigurationInterface nil)
  this)

    
(defn jinit_1_oLorg_w3c_dom_Node_ [this p_node]
  (let [ l_node (volatile! p_node) l_chileNodeList (volatile! nil) l_server (volatile! nil) l_userName (volatile! nil) l_password (volatile! nil) l_path (volatile! nil)]
    nil (jinitfields this)
        (JR/invoke this :jm_setFtpConfigurationInterface_1 (FtpConfiguration/jnew_0))
        (vreset! l_chileNodeList (JR/invoke @l_node :jm_getChildNodes_0))
        (vreset! l_server (JR/scall 'DomNodeHelper :jm_getTextNodeValue_2 (JR/sget 'FtpConfigurationData "SERVER") @l_chileNodeList))
        (JR/invoke (JR/invoke this :jm_getFtpConfigurationInterface_0) :jm_setServer_1 @l_server)
        (vreset! l_userName (JR/scall 'DomNodeHelper :jm_getTextNodeValue_2 (JR/sget 'FtpConfigurationData "USERNAME") @l_chileNodeList))
        (JR/invoke (JR/invoke this :jm_getFtpConfigurationInterface_0) :jm_setUserName_1 @l_userName)
        (vreset! l_password (JR/scall 'DomNodeHelper :jm_getTextNodeValue_2 (JR/sget 'FtpConfigurationData "PASSWORD") @l_chileNodeList))
        (JR/invoke (JR/invoke this :jm_getFtpConfigurationInterface_0) :jm_setPassword_1 @l_password)
        (vreset! l_path (JR/scall 'DomNodeHelper :jm_getTextNodeValue_2 (JR/sget 'FtpConfigurationData "PATH") @l_chileNodeList))
        (JR/invoke (JR/invoke this :jm_getFtpConfigurationInterface_0) :jm_setPath_1 @l_path))
  this)

(declare jinit_1_oLorg_w3c_dom_Node_ jinit_1_oLorg_allbinary_logic_communication_ftp_configuration_FtpConfigurationInterface_)
(defn jinit_1 [& jargs]
  (JR/overload "jinit_1" [["Lorg/w3c/dom/Node;" jinit_1_oLorg_w3c_dom_Node_]["Lorg/allbinary/logic/communication/ftp/configuration/FtpConfigurationInterface;" jinit_1_oLorg_allbinary_logic_communication_ftp_configuration_FtpConfigurationInterface_]] (rest jargs) jargs))

(defn jnew_1 [p_node ]
  (let [o (JR/alloc 'FtpConfigurationView)] (jinit_1 o p_node) o))

    
(defn jinit_1_oLorg_allbinary_logic_communication_ftp_configuration_FtpConfigurationInterface_ [this p_ftpConfigurationInterface]
  (let [ l_ftpConfigurationInterface (volatile! p_ftpConfigurationInterface)]
    nil (jinitfields this)
        (JR/invoke this :jm_setFtpConfigurationInterface_1 @l_ftpConfigurationInterface))
  this)

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_ftpConfigurationMapping (volatile! nil) l_hashMap (volatile! nil) l_node (volatile! nil)]
        (vreset! l_ftpConfigurationMapping (FtpConfigurationMapping/jnew_1 (JR/invoke this :jm_getFtpConfigurationInterface_0)))
        (vreset! l_hashMap (JR/invoke @l_ftpConfigurationMapping :jm_toHashMap_0))
        (vreset! l_node (JR/scall 'ModDomHelper :jm_createNameValueNodes_3 @l_document (JR/sget 'FtpConfigurationData "NAME") @l_hashMap))
        @l_node))
(JR/signature 'FtpConfigurationView :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)

    
(defn jm_getFtpConfigurationInterface_0 [this]
  (let []
        (JR/fget this :ftpConfigurationInterface)))

    
(defn jm_setFtpConfigurationInterface_1 [this p_ftpConfigurationInterface]
  (let [ l_ftpConfigurationInterface (volatile! p_ftpConfigurationInterface)]
        (JR/fset this :ftpConfigurationInterface @l_ftpConfigurationInterface)))
(JR/signature 'FtpConfigurationView :jm_setFtpConfigurationInterface_1 "Lorg/allbinary/logic/communication/ftp/configuration/FtpConfigurationInterface;" 'jm_setFtpConfigurationInterface_1)



