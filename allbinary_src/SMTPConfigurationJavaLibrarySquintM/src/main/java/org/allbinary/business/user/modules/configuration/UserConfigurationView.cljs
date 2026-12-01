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

(ns UserConfigurationView (:require-macros [JR]))

(JR/register 'UserConfigurationView nil '[DomNodeInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :userConfigurationInterface nil)
  this)

    
(defn jinit_1_oLorg_w3c_dom_Node_ [this p_node]
  (let [ l_node (volatile! p_node) l_childNodeList (volatile! nil) l_emailConfigurationNode (volatile! nil) l_userEmailConfigurationView (volatile! nil) l_userEmailConfigurationInterface (volatile! nil) l_timeCreatedNode (volatile! nil) l_timeCreatedView (volatile! nil) l_timeLastModifiedNode (volatile! nil) l_timeLastModifiedView (volatile! nil)]
    nil (jinitfields this)
        (JR/fset this :userConfigurationInterface (UserConfiguration/jnew_0))
        (vreset! l_childNodeList (JR/invoke @l_node :jm_getChildNodes_0))
        (vreset! l_emailConfigurationNode (JR/scall 'DomSearchHelper :jm_getNode_2 (JR/sget 'UserEmailConfigurationData "NAME") @l_childNodeList))
        (vreset! l_userEmailConfigurationView (UserEmailConfigurationView/jnew_1 @l_emailConfigurationNode))
        (vreset! l_userEmailConfigurationInterface (JR/invoke @l_userEmailConfigurationView :jm_getEmailConfigurationInterface_0))
        (JR/invoke (JR/fget this :userConfigurationInterface) :jm_setUserEmailConfigurationInterface_1 @l_userEmailConfigurationInterface)
        (vreset! l_timeCreatedNode (JR/scall 'DomSearchHelper :jm_getNode_2 (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :TIMECREATED) @l_childNodeList))
        (vreset! l_timeCreatedView (TimeCreatedView/jnew_1 @l_timeCreatedNode))
        (JR/invoke (JR/fget this :userConfigurationInterface) :jm_setTimeCreated_1 (JR/invoke @l_timeCreatedView :jm_getTimeCreated_0))
        (vreset! l_timeLastModifiedNode (JR/scall 'DomSearchHelper :jm_getNode_2 (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :LASTMODIFIED) @l_childNodeList))
        (vreset! l_timeLastModifiedView (TimeLastModifiedView/jnew_1 @l_timeLastModifiedNode))
        (JR/invoke (JR/fget this :userConfigurationInterface) :jm_setTimeLastModified_1 (JR/invoke @l_timeLastModifiedView :jm_getTimeLastModified_0)))
  this)

(declare jinit_1_oLorg_w3c_dom_Node_ jinit_1_oLorg_allbinary_business_user_modules_configuration_UserConfigurationInterface_)
(defn jinit_1 [& jargs]
  (JR/overload "jinit_1" [["Lorg/w3c/dom/Node;" jinit_1_oLorg_w3c_dom_Node_]["Lorg/allbinary/business/user/modules/configuration/UserConfigurationInterface;" jinit_1_oLorg_allbinary_business_user_modules_configuration_UserConfigurationInterface_]] (rest jargs) jargs))

(defn jnew_1 [p_node ]
  (let [o (JR/alloc 'UserConfigurationView)] (jinit_1 o p_node) o))

    
(defn jinit_1_oLorg_allbinary_business_user_modules_configuration_UserConfigurationInterface_ [this p_userConfigurationInterface]
  (let [ l_userConfigurationInterface (volatile! p_userConfigurationInterface)]
    nil (jinitfields this)
        (JR/fset this :userConfigurationInterface @l_userConfigurationInterface))
  this)

    
(defn jm_getUserConfigurationInterface_0 [this]
  (let []
        (JR/fget this :userConfigurationInterface)))

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_node (volatile! nil) l_userEmailConfigurationView (volatile! nil) l_timeCreatedView (volatile! nil) l_timeLastModifiedView (volatile! nil)]
        (vreset! l_node (JR/invoke @l_document :jm_createElement_1 (JR/sget 'UserConfigurationData "NAME")))
        (vreset! l_userEmailConfigurationView (UserEmailConfigurationView/jnew_1 (JR/invoke (JR/fget this :userConfigurationInterface) :jm_getUserEmailConfigurationInterface_0)))
        (JR/invoke @l_node :jm_appendChild_1 (JR/invoke @l_userEmailConfigurationView :jm_toXmlNode_1 @l_document))
        (vreset! l_timeCreatedView (TimeCreatedView/jnew_1 (JR/invoke (JR/fget this :userConfigurationInterface) :jm_getTimeCreated_0)))
        (JR/invoke @l_node :jm_appendChild_1 (JR/invoke @l_timeCreatedView :jm_toXmlNode_1 @l_document))
        (vreset! l_timeLastModifiedView (TimeLastModifiedView/jnew_1 (JR/invoke (JR/fget this :userConfigurationInterface) :jm_getTimeLastModified_0)))
        (JR/invoke @l_node :jm_appendChild_1 (JR/invoke @l_timeLastModifiedView :jm_toXmlNode_1 @l_document))
        @l_node))
(JR/signature 'UserConfigurationView :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)



