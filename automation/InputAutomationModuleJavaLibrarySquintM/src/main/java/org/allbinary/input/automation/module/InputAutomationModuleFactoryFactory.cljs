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
;; package org.allbinary.input.automation.module

(ns InputAutomationModuleFactoryFactory (:require-macros [JR]))

(JR/register 'InputAutomationModuleFactoryFactory nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :hashMap nil)
  (JR/fdefault this :defaultListModelHelper nil)
  (JR/fdefault this :helpSetListenerInterface nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_2 [this p_inputAutomationModuleConfigurations p_helpSetListenerInterface]
  (let [ l_inputAutomationModuleConfigurations (volatile! p_inputAutomationModuleConfigurations) l_helpSetListenerInterface (volatile! p_helpSetListenerInterface) l_collection (volatile! nil) l_iterator (volatile! nil) l_inputAutomationModuleConfiguration (volatile! nil)]
    nil (jinitfields this)
        (JR/fset this :helpSetListenerInterface @l_helpSetListenerInterface)
        (JR/fset this :defaultListModelHelper (DefaultListModelHelper/jnew_0))
        (JR/fset this :hashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (vreset! l_collection (JR/invoke (JR/invoke @l_inputAutomationModuleConfigurations :jm_getHashMap_0) :jm_values_0))
        (vreset! l_iterator (JR/invoke @l_collection :jm_iterator_0))
        (vreset! l_inputAutomationModuleConfiguration nil)
        (JR/jwhile false false (JR/invoke @l_iterator :jm_hasNext_0)
            (vreset! l_inputAutomationModuleConfiguration (JR/invoke @l_iterator :jm_next_0))
            (JR/invoke this :jm_add_1 @l_inputAutomationModuleConfiguration))
        (JR/invoke (JR/fget this :defaultListModelHelper) :jm_initDefaultModelList_0)
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (str (JR/s (str (JR/s (str (JR/s "Loaded ") (JR/s (JR/invoke (JR/fget this :hashMap) :jm_size_0)))) (JR/s "/"))) (JR/s (JR/invoke (JR/invoke (JR/fget this :defaultListModelHelper) :jm_getListModel_0) :jm_getSize_0)))) (JR/s " Input Automation Modules")) this "Contructor"))
  this)

(defn jnew_2 [p_inputAutomationModuleConfigurations p_helpSetListenerInterface ]
  (let [o (JR/alloc 'InputAutomationModuleFactoryFactory)] (jinit_2 o p_inputAutomationModuleConfigurations p_helpSetListenerInterface) o))

    
(defn jm_add_1 [this p_inputAutomationModuleConfiguration]
  (let [ l_inputAutomationModuleConfiguration (volatile! p_inputAutomationModuleConfiguration) l_inputAutomationModuleInterface (volatile! nil) l_helpSet (volatile! nil) l_helpSetEvent (volatile! nil)]
        (vreset! l_inputAutomationModuleInterface (JR/invoke @l_inputAutomationModuleConfiguration :jm_getInputAutomationModuleInterface_0))
        (JR/invoke (JR/fget this :hashMap) :jm_put_2 (JR/invoke @l_inputAutomationModuleConfiguration :jm_getName_0) @l_inputAutomationModuleInterface)
        (JR/invoke (JR/fget this :defaultListModelHelper) :jm_add_1 (JR/invoke @l_inputAutomationModuleConfiguration :jm_getName_0))
        (vreset! l_helpSet (JR/invoke @l_inputAutomationModuleInterface :jm_getHelpSet_0))
        (if (not (JR/scall 'JavaHelpSetNotifier :jm_isNotified_1 @l_helpSet))
            (do
            (vreset! l_helpSetEvent (JR/jvm-new javax.help.event.HelpSetEvent this @l_helpSet javax.help.event.HelpSetEvent/HELPSET_ADDED))
            (JR/invoke (JR/fget this :helpSetListenerInterface) :jm_helpSetAdded_1 @l_helpSetEvent)))))
(JR/signature 'InputAutomationModuleFactoryFactory :jm_add_1 "Lorg/allbinary/input/automation/module/configuration/InputAutomationModuleConfiguration;" 'jm_add_1)

    
(defn jm_getListModel_0 [this]
  (let []
        (JR/invoke (JR/fget this :defaultListModelHelper) :jm_getListModel_0)))

    
(defn jm_getInstance_1 [this p_moduleName]
  (let [ l_moduleName (volatile! p_moduleName) l_commonStrings (volatile! nil) l_inputAutomationModuleFactoryInterface (volatile! nil)]
        (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Getting Module: ") (JR/s @l_moduleName)) this (JR/fget @l_commonStrings :GET_INSTANCE))
        (vreset! l_inputAutomationModuleFactoryInterface (JR/invoke (JR/fget this :hashMap) :jm_get_1 @l_moduleName))
        (if (nil? @l_inputAutomationModuleFactoryInterface)
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (str (JR/s "Module: ") (JR/s @l_moduleName))) (JR/s " was null")) this (JR/fget @l_commonStrings :GET_INSTANCE))))
        @l_inputAutomationModuleFactoryInterface))
(JR/signature 'InputAutomationModuleFactoryFactory :jm_getInstance_1 "Ljava/lang/String;" 'jm_getInstance_1)



