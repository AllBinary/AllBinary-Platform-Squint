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
;; package org.allbinary.logic.communication.smtp.event.handler.factory

(ns StoreAdminUserEmailEventHandlerSingletons (:require-macros [JR]))

(JR/register 'StoreAdminUserEmailEventHandlerSingletons nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (StoreAdminUserEmailEventHandlerSingletons/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :userEmailEventHandlerHashMap nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :userEmailEventHandlerHashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (StoreAdminUserEmailEventHandlerSingletons/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :EMAILLOGGING))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR)))))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'StoreAdminUserEmailEventHandlerSingletons)] (jinit_0 o) o))

    
(defn jm_getInstance_3 [this p_userEmailEventNameData p_abeClientInformation p_storeFrontInterface]
  (let [ l_userEmailEventNameData (volatile! p_userEmailEventNameData) l_abeClientInformation (volatile! p_abeClientInformation) l_storeFrontInterface (volatile! p_storeFrontInterface) l_userEmailEventHandler (volatile! nil) l_userVector (volatile! nil) l_newUserEmailEventHandler (volatile! nil)]
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :EMAILLOGGING))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this (JR/fget (JR/fget this :commonStrings) :GET_INSTANCE))))
        (vreset! l_userEmailEventHandler (JR/invoke (JR/fget this :userEmailEventHandlerHashMap) :jm_get_1 @l_userEmailEventNameData))
        (if (nil? @l_userEmailEventHandler)
            (do
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :EMAILLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Creating New Named UserEmailEventHandler" this (JR/fget (JR/fget this :commonStrings) :GET_INSTANCE))))
            (vreset! l_userVector (JR/invoke (JR/scall 'UserEntityFactory :jm_getInstance_0) :jm_getStoreManagers_1 @l_storeFrontInterface))
            (vreset! l_newUserEmailEventHandler (JR/invoke (JR/scall 'EmailEventHandlerUtil :jm_getInstance_0) :jm_getEventHandler_3 @l_abeClientInformation @l_userEmailEventNameData @l_userVector))
            (JR/invoke (JR/fget this :userEmailEventHandlerHashMap) :jm_put_2 @l_userEmailEventNameData @l_newUserEmailEventHandler)
            @l_newUserEmailEventHandler)
            (do
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :EMAILLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Returning existing UserEmailEventHandler" this (JR/fget (JR/fget this :commonStrings) :GET_INSTANCE))))
            @l_userEmailEventHandler))))
(JR/signature 'StoreAdminUserEmailEventHandlerSingletons :jm_getInstance_3 "Lorg/allbinary/logic/communication/smtp/event/UserEmailEventNameData;Lorg/allbinary/logic/system/security/licensing/AbeClientInformationInterface;Lorg/allbinary/business/context/modules/storefront/StoreFrontInterface;" 'jm_getInstance_3)



