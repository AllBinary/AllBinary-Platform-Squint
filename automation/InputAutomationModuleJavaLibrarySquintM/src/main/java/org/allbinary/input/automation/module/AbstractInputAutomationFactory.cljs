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

(ns AbstractInputAutomationFactory (:require-macros [JR]))

(JR/register 'AbstractInputAutomationFactory 'InputAutomationModuleFactoryInterface '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :name nil)
  (JR/fdefault this :jPanel nil)
  (JR/fdefault this :helpSet nil)
  this)

    
(defn jinit_3 [this p_name p_jPanel p_helpSet]
  (let [ l_name (volatile! p_name) l_jPanel (volatile! p_jPanel) l_helpSet (volatile! p_helpSet)]
    (InputAutomationModuleFactoryInterface/jinit_0 this) (jinitfields this)
        (JR/fset this :name @l_name)
        (JR/fset this :jPanel @l_jPanel)
        (JR/fset this :helpSet @l_helpSet))
  this)

(defn jnew_3 [p_name p_jPanel p_helpSet ]
  (let [o (JR/alloc 'AbstractInputAutomationFactory)] (jinit_3 o p_name p_jPanel p_helpSet) o))

    
(defn jinit_2 [this p_name p_jPanel]
  (let [ l_name (volatile! p_name) l_jPanel (volatile! p_jPanel) l_url (volatile! nil)]
    (InputAutomationModuleFactoryInterface/jinit_0 this) (jinitfields this)
        (JR/fset this :name @l_name)
        (JR/fset this :jPanel @l_jPanel)
        (vreset! l_url (JR/invoke (JR/class-name this) :jm_getResource_1 "/help/Help.hs"))
        (JR/fset this :helpSet (JR/invoke (JR/scall 'JavaHelpUtil :jm_getInstance_0) :jm_getHelpSet_1 @l_url)))
  this)

(defn jnew_2 [p_name p_jPanel ]
  (let [o (JR/alloc 'AbstractInputAutomationFactory)] (jinit_2 o p_name p_jPanel) o))

    
(defn jm_getName_0 [this]
  (let []
        (JR/fget this :name)))

    
(defn jm_getConfigurationJPanel_0 [this]
  (let []
        (JR/fget this :jPanel)))

    
(defn jm_getHelpSet_0 [this]
  (let []
        (JR/fget this :helpSet)))



