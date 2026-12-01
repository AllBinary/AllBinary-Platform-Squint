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

(ns UserConfigurationInterfaceFactory (:require-macros [JR]))

(JR/register 'UserConfigurationInterfaceFactory nil '[])

(def jsv_configurationName (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_configurationName [] (JR/ensure-init jclinit-state jclinit) @jsv_configurationName)
(defn jstatic_set_configurationName [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_configurationName v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_configurationName "DefaultUserConfiguration")
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'UserConfigurationInterfaceFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_1_oLorg_w3c_dom_Document_ [p_document]
  (let [this nil l_document (volatile! p_document) l_configurationNode (volatile! nil)]
        (vreset! l_configurationNode (JR/scall 'DomSearchHelper :jm_getNode_2 (JR/sget 'UserConfigurationData "NAME") (JR/invoke @l_document :jm_getChildNodes_0)))
        (JR/invoke (UserConfigurationView/jnew_1 @l_configurationNode) :jm_getUserConfigurationInterface_0)))

(declare jm_getInstance_1_oLorg_w3c_dom_Document_ jm_getInstance_1_oLorg_allbinary_business_user_role_UserRole_)
(defn jm_getInstance_1 [& jargs]
  (JR/overload "jm_getInstance_1" [["Lorg/w3c/dom/Document;" jm_getInstance_1_oLorg_w3c_dom_Document_]["Lorg/allbinary/business/user/role/UserRole;" jm_getInstance_1_oLorg_allbinary_business_user_role_UserRole_]] jargs jargs))

    
(defn jm_getInstance_1_oLorg_allbinary_business_user_role_UserRole_ [p_userRole]
  (let [this nil l_userRole (volatile! p_userRole) l_abPath (volatile! nil) l_documentString (volatile! nil) l_document (volatile! nil)]
        (vreset! l_abPath (AbPath/jnew_2 (str (JR/s (JR/scall 'URLGLOBALS :jm_getMainPath_0)) (JR/s (JR/fget (JR/scall 'FREEBLISKET_PATH_GLOBALS :jm_getInstance_0) :USERCONFIGURATIONPATH))) (str (JR/s (str (JR/s (str (JR/s (UserConfigurationInterfaceFactory/jstatic_configurationName)) (JR/s (JR/to-string-of @l_userRole)))) (JR/s (JR/fget (JR/scall 'AbPathData :jm_getInstance_0) :EXTENSION_SEP)))) (JR/s (JR/sget 'UserConfigurationData "UNCRYPTED_EXTENSION")))))
        (vreset! l_documentString (JR/invoke (CryptFileReader/jnew_2 (JR/sget 'UserConfigurationData "UNCRYPTED_EXTENSION") (JR/sget 'UserConfigurationData "ENCRYPTED_EXTENSION")) :jm_get_1 @l_abPath))
        (vreset! l_document (JR/scall 'DomDocumentHelper :jm_create_1 @l_documentString))
        (UserConfigurationInterfaceFactory/jm_getInstance_1 @l_document)))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (UserConfiguration/jnew_0)))



