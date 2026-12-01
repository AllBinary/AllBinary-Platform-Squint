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

(ns UserEmailEventsConfigurationView (:require-macros [JR]))

(JR/register 'UserEmailEventsConfigurationView nil '[DomNodeInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :userEmailEventsConfigurationInterface nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

    
(defn jinit_1_oLorg_w3c_dom_Node_ [this p_node]
  (let [ l_node (volatile! p_node) l_childNodeList (volatile! nil) l_emailEventConfigurationNodeVector (volatile! nil) l_size (volatile! nil) l_userEmailConfigurationNode (volatile! nil) l_userEmailEventConfigurationView (volatile! nil) l_index (volatile! nil)]
    nil (jinitfields this)
        (JR/fset this :userEmailEventsConfigurationInterface (UserEmailEventsConfiguration/jnew_0))
        (vreset! l_childNodeList (JR/invoke @l_node :jm_getChildNodes_0))
        (vreset! l_emailEventConfigurationNodeVector (JR/scall 'DomSearchHelper :jm_getAllNodesNoThrow_2 (JR/sget 'UserEmailEventConfigurationData "NAME") @l_childNodeList))
        (vreset! l_size (JR/invoke @l_emailEventConfigurationNodeVector :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_userEmailConfigurationNode (JR/invoke @l_emailEventConfigurationNodeVector :jm_get_1 @l_index))
            (vreset! l_userEmailEventConfigurationView (UserEmailEventConfigurationView/jnew_1 @l_userEmailConfigurationNode))
            (JR/invoke (JR/fget this :userEmailEventsConfigurationInterface) :jm_addUserEmailEventConfiguration_1 (JR/invoke @l_userEmailEventConfigurationView :jm_getUserEmailEventConfigurationInterface_0)))))
  this)

(declare jinit_1_oLorg_w3c_dom_Node_ jinit_1_oLorg_allbinary_logic_communication_smtp_configuration_user_event_UserEmailEventsConfigurationInterface_)
(defn jinit_1 [& jargs]
  (JR/overload "jinit_1" [["Lorg/w3c/dom/Node;" jinit_1_oLorg_w3c_dom_Node_]["Lorg/allbinary/logic/communication/smtp/configuration/user/event/UserEmailEventsConfigurationInterface;" jinit_1_oLorg_allbinary_logic_communication_smtp_configuration_user_event_UserEmailEventsConfigurationInterface_]] (rest jargs) jargs))

(defn jnew_1 [p_node ]
  (let [o (JR/alloc 'UserEmailEventsConfigurationView)] (jinit_1 o p_node) o))

    
(defn jinit_1_oLorg_allbinary_logic_communication_smtp_configuration_user_event_UserEmailEventsConfigurationInterface_ [this p_userEmailEventsConfigurationInterface]
  (let [ l_userEmailEventsConfigurationInterface (volatile! p_userEmailEventsConfigurationInterface)]
    nil (jinitfields this)
        (JR/fset this :userEmailEventsConfigurationInterface @l_userEmailEventsConfigurationInterface))
  this)

    
(defn jm_getUserEmailEventsConfigurationInterface_0 [this]
  (let []
        (JR/fget this :userEmailEventsConfigurationInterface)))

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_userEmailConfigurationMapping (volatile! nil) l_node (volatile! nil) l_emailEventHashMap (volatile! nil) l_set (volatile! nil) l_eventNameArray (volatile! nil) l_size (volatile! nil) l_eventName (volatile! nil) l_userEmailEventsConfigurationInterface (volatile! nil) l_userEmailEventConfigurationView (volatile! nil) l_index (volatile! nil)]
        (vreset! l_userEmailConfigurationMapping (UserEmailEventsConfigurationMapping/jnew_1 (JR/fget this :userEmailEventsConfigurationInterface)))
        (vreset! l_node (JR/invoke @l_document :jm_createElement_1 (JR/sget 'UserEmailEventsConfigurationData "NAME")))
        (vreset! l_emailEventHashMap (JR/invoke (JR/invoke this :jm_getUserEmailEventsConfigurationInterface_0) :jm_getEventConfigurationHashMap_0))
        (vreset! l_set (JR/invoke @l_emailEventHashMap :jm_keySet_0))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :EMAILLOGGING))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Number Of Email Events Specified in file: ") (JR/s (JR/invoke @l_set :jm_size_0))) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR))))
        (vreset! l_eventNameArray (JR/invoke @l_set :jm_toArray_0))
        (vreset! l_size (JR/alen @l_eventNameArray))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_eventName (JR/aget* @l_eventNameArray @l_index))
            (vreset! l_userEmailEventsConfigurationInterface (JR/invoke @l_emailEventHashMap :jm_get_1 @l_eventName))
            (vreset! l_userEmailEventConfigurationView (UserEmailEventConfigurationView/jnew_1 @l_userEmailEventsConfigurationInterface))
            (JR/invoke @l_node :jm_appendChild_1 (JR/invoke @l_userEmailEventConfigurationView :jm_toXmlNode_1 @l_document))))
        @l_node))
(JR/signature 'UserEmailEventsConfigurationView :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)



