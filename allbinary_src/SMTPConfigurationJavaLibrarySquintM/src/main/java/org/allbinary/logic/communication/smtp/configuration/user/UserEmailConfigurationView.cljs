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
;; package org.allbinary.logic.communication.smtp.configuration.user

(ns UserEmailConfigurationView (:require-macros [JR]))

(JR/register 'UserEmailConfigurationView nil '[DomNodeInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :userEmailConfigurationInterface nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

    
(defn jinit_1_oLorg_w3c_dom_Node_ [this p_node]
  (let [ l_node (volatile! p_node) l_childNodeList (volatile! nil) l_userEmailEventsConfigurationNode (volatile! nil) l_userEmailEventsConfigurationView (volatile! nil)]
    nil (jinitfields this)
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :EMAILLOGGING))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR))))
        (JR/fset this :userEmailConfigurationInterface (UserEmailConfiguration/jnew_0))
        (vreset! l_childNodeList (JR/invoke @l_node :jm_getChildNodes_0))
        (vreset! l_userEmailEventsConfigurationNode (JR/scall 'DomSearchHelper :jm_getNodeNoThrow_2 (JR/sget 'UserEmailEventsConfigurationData "NAME") @l_childNodeList))
        (vreset! l_userEmailEventsConfigurationView (UserEmailEventsConfigurationView/jnew_1 @l_userEmailEventsConfigurationNode))
        (JR/invoke (JR/fget this :userEmailConfigurationInterface) :jm_setUserEmailEventsConfigurationInterface_1 (JR/invoke @l_userEmailEventsConfigurationView :jm_getUserEmailEventsConfigurationInterface_0)))
  this)

(declare jinit_1_oLorg_w3c_dom_Node_ jinit_1_oLorg_allbinary_logic_communication_smtp_configuration_user_UserEmailConfigurationInterface_)
(defn jinit_1 [& jargs]
  (JR/overload "jinit_1" [["Lorg/w3c/dom/Node;" jinit_1_oLorg_w3c_dom_Node_]["Lorg/allbinary/logic/communication/smtp/configuration/user/UserEmailConfigurationInterface;" jinit_1_oLorg_allbinary_logic_communication_smtp_configuration_user_UserEmailConfigurationInterface_]] (rest jargs) jargs))

(defn jnew_1 [p_node ]
  (let [o (JR/alloc 'UserEmailConfigurationView)] (jinit_1 o p_node) o))

    
(defn jinit_1_oLorg_allbinary_logic_communication_smtp_configuration_user_UserEmailConfigurationInterface_ [this p_userEmailConfigurationInterface]
  (let [ l_userEmailConfigurationInterface (volatile! p_userEmailConfigurationInterface)]
    nil (jinitfields this)
        (JR/fset this :userEmailConfigurationInterface @l_userEmailConfigurationInterface))
  this)

    
(defn jm_getEmailConfigurationInterface_0 [this]
  (let []
        (JR/fget this :userEmailConfigurationInterface)))

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_emailConfigurationMapping (volatile! nil) l_hashMap (volatile! nil) l_node (volatile! nil) l_userEmailConfigurationInterface (volatile! nil) l_userEmailEventsConfigurationInterface (volatile! nil) l_userEmailEventsConfigurationView (volatile! nil)]
        (vreset! l_emailConfigurationMapping (UserEmailConfigurationMapping/jnew_1 (JR/fget this :userEmailConfigurationInterface)))
        (vreset! l_hashMap (JR/invoke @l_emailConfigurationMapping :jm_toHashMap_0))
        (vreset! l_node (JR/scall 'ModDomHelper :jm_createNameValueNodes_3 @l_document (JR/sget 'UserEmailConfigurationData "NAME") @l_hashMap))
        (vreset! l_userEmailConfigurationInterface (JR/invoke this :jm_getEmailConfigurationInterface_0))
        (vreset! l_userEmailEventsConfigurationInterface (JR/invoke @l_userEmailConfigurationInterface :jm_getUserEmailEventsConfigurationInterface_0))
        (vreset! l_userEmailEventsConfigurationView (UserEmailEventsConfigurationView/jnew_1 @l_userEmailEventsConfigurationInterface))
        (JR/invoke @l_node :jm_appendChild_1 (JR/invoke @l_userEmailEventsConfigurationView :jm_toXmlNode_1 @l_document))
        @l_node))
(JR/signature 'UserEmailConfigurationView :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)



