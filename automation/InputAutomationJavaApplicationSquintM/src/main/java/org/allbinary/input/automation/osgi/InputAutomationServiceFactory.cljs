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
;; package org.allbinary.input.automation.osgi

(ns InputAutomationServiceFactory (:require-macros [JR]))

(JR/register 'InputAutomationServiceFactory nil '[ServiceFactory])

(def jsv_inputAutomationServiceFactory (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_inputAutomationServiceFactory [] (JR/ensure-init jclinit-state jclinit) @jsv_inputAutomationServiceFactory)
(defn jstatic_set_inputAutomationServiceFactory [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_inputAutomationServiceFactory v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_inputAutomationServiceFactory (InputAutomationServiceFactory/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'InputAutomationServiceFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (InputAutomationServiceFactory/jstatic_inputAutomationServiceFactory)))

    
(defn jm_getService_2 [this p_bundle p_registration]
  (let [ l_bundle (volatile! p_bundle) l_registration (volatile! p_registration)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this "getService")
        (JR/scall 'InputAutomationJFrame :jm_getInstance_0)))
(JR/signature 'InputAutomationServiceFactory :jm_getService_2 "Lorg/osgi/framework/Bundle;Lorg/osgi/framework/ServiceRegistration;" 'jm_getService_2)

    
(defn jm_ungetService_3 [this p_bundle p_registration p_service]
  (let [ l_bundle (volatile! p_bundle) l_registration (volatile! p_registration) l_service (volatile! p_service)]
        nil))
(JR/signature 'InputAutomationServiceFactory :jm_ungetService_3 "Lorg/osgi/framework/Bundle;Lorg/osgi/framework/ServiceRegistration;Ljava/lang/Object;" 'jm_ungetService_3)



