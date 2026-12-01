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
;; package org.allbinary.logic.communication.smtp.configuration.user.event

(ns UserEmailEventConfigurationView (:require-macros [JR]))

(JR/register 'UserEmailEventConfigurationView nil '[DomNodeInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :userEmailEventConfigurationInterface nil)
  this)

    
(defn jinit_1_oLorg_w3c_dom_Node_ [this p_node]
  (let [ l_node (volatile! p_node) l_childNodeList (volatile! nil) l_hashMap (volatile! nil) l_name (volatile! nil) l_eventListenerClassPath (volatile! nil)]
    nil (jinitfields this)
        (vreset! l_childNodeList (JR/invoke @l_node :jm_getChildNodes_0))
        (vreset! l_hashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (vreset! l_name (JR/scall 'DomNodeHelper :jm_getTextNodeValue_2 (JR/sget 'UserEmailEventConfigurationData "NAME") @l_childNodeList))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'UserEmailEventConfigurationData "NAME") @l_name)
        (vreset! l_eventListenerClassPath (JR/scall 'DomNodeHelper :jm_getTextNodeValue_2 (JR/sget 'UserEmailEventConfigurationData "LISTENER_CLASSPATH") @l_childNodeList))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'UserEmailEventConfigurationData "LISTENER_CLASSPATH") @l_eventListenerClassPath)
        (JR/invoke this :jm_setUserEmailEventConfigurationInterface_1 (UserEmailEventConfiguration/jnew_1 @l_hashMap)))
  this)

(declare jinit_1_oLorg_w3c_dom_Node_ jinit_1_oLorg_allbinary_logic_communication_smtp_configuration_user_event_UserEmailEventConfigurationInterface_)
(defn jinit_1 [& jargs]
  (JR/overload "jinit_1" [["Lorg/w3c/dom/Node;" jinit_1_oLorg_w3c_dom_Node_]["Lorg/allbinary/logic/communication/smtp/configuration/user/event/UserEmailEventConfigurationInterface;" jinit_1_oLorg_allbinary_logic_communication_smtp_configuration_user_event_UserEmailEventConfigurationInterface_]] (rest jargs) jargs))

(defn jnew_1 [p_node ]
  (let [o (JR/alloc 'UserEmailEventConfigurationView)] (jinit_1 o p_node) o))

    
(defn jinit_1_oLorg_allbinary_logic_communication_smtp_configuration_user_event_UserEmailEventConfigurationInterface_ [this p_userEmailEventConfigurationInterface]
  (let [ l_userEmailEventConfigurationInterface (volatile! p_userEmailEventConfigurationInterface)]
    nil (jinitfields this)
        (JR/invoke this :jm_setUserEmailEventConfigurationInterface_1 @l_userEmailEventConfigurationInterface))
  this)

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_userEmailEventConfigurationMapping (volatile! nil) l_hashMap (volatile! nil) l_node (volatile! nil)]
        (vreset! l_userEmailEventConfigurationMapping (UserEmailEventConfigurationMapping/jnew_1 (JR/invoke this :jm_getUserEmailEventConfigurationInterface_0)))
        (vreset! l_hashMap (JR/invoke @l_userEmailEventConfigurationMapping :jm_toHashMap_0))
        (vreset! l_node (JR/scall 'ModDomHelper :jm_createNameValueNodes_3 @l_document (JR/sget 'UserEmailEventConfigurationData "NAME") @l_hashMap))
        @l_node))
(JR/signature 'UserEmailEventConfigurationView :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)

    
(defn jm_getUserEmailEventConfigurationInterface_0 [this]
  (let []
        (JR/fget this :userEmailEventConfigurationInterface)))

    
(defn jm_setUserEmailEventConfigurationInterface_1 [this p_userEmailEventConfigurationInterface]
  (let [ l_userEmailEventConfigurationInterface (volatile! p_userEmailEventConfigurationInterface)]
        (JR/fset this :userEmailEventConfigurationInterface @l_userEmailEventConfigurationInterface)))
(JR/signature 'UserEmailEventConfigurationView :jm_setUserEmailEventConfigurationInterface_1 "Lorg/allbinary/logic/communication/smtp/configuration/user/event/UserEmailEventConfigurationInterface;" 'jm_setUserEmailEventConfigurationInterface_1)



