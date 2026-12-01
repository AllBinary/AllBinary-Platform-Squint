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
;; package org.allbinary.input.automation.module.osgi

(ns InputAutomationModuleOSGIServiceVisitor (:require-macros [JR]))

(JR/register 'InputAutomationModuleOSGIServiceVisitor nil '[OSGIServiceVisitorInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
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
  (let [o (JR/alloc 'InputAutomationModuleOSGIServiceVisitor)] (jinit_0 o) o))

    
(defn jm_visit_1_oLjava_lang_Object_ [this p_anyType]
  (let [ l_anyType (volatile! p_anyType)]
        (JR/invoke this :jm_visit_1 @l_anyType)))
(JR/signature 'InputAutomationModuleOSGIServiceVisitor :jm_visit_1 "Ljava/lang/Object;" 'jm_visit_1_oLjava_lang_Object_)

(declare jm_visit_1_oLjava_lang_Object_ jm_visit_1_oLorg_allbinary_osgi_OSGIServiceInterface_)
(defn jm_visit_1 [& jargs]
  (JR/overload "jm_visit_1" [["Ljava/lang/Object;" jm_visit_1_oLjava_lang_Object_]["Lorg/allbinary/osgi/OSGIServiceInterface;" jm_visit_1_oLorg_allbinary_osgi_OSGIServiceInterface_]] (rest jargs) jargs))

    
(defn jm_visit_1_oLorg_allbinary_osgi_OSGIServiceInterface_ [this p_osgiServiceInterface]
  (let [ l_osgiServiceInterface (volatile! p_osgiServiceInterface) l_inputAutomationModuleService (volatile! nil) l_inputAutomationModuleInterfaceArray (volatile! nil) l_index (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_inputAutomationModuleService @l_osgiServiceInterface)
            (vreset! l_inputAutomationModuleInterfaceArray (JR/invoke @l_inputAutomationModuleService :jm_getInputAutomationModuleInterfaceArray_0))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index (JR/alen @l_inputAutomationModuleInterfaceArray)) (do (JR/vinc l_index 1 :int false))
                (JR/invoke (JR/scall 'InputAutomationJFrame :jm_getInstance_0) :jm_onAdd_1 (JR/scall 'InputAutomationConfigurationUtil :jm_getChangeEvent_1 (JR/aget* @l_inputAutomationModuleInterfaceArray @l_index)))))
            (JR/jreturn true))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "visit" @l_e)
            (JR/jreturn false)) :else (throw jt))))))))
(JR/signature 'InputAutomationModuleOSGIServiceVisitor :jm_visit_1 "Lorg/allbinary/osgi/OSGIServiceInterface;" 'jm_visit_1_oLorg_allbinary_osgi_OSGIServiceInterface_)



