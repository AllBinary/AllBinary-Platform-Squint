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
;; package org.allbinary.logic.communication.smtp.info

(ns AdminEmailInfo (:require-macros [JR]))

(JR/register 'AdminEmailInfo 'BasicEmailInfo '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_2 [this p_subject p_textBody]
  (let [ l_subject (volatile! p_subject) l_textBody (volatile! p_textBody) l_commonStrings (volatile! nil)]
        (BasicEmailInfo/jinit_2 this @l_subject @l_textBody) (jinitfields this)
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :EMAILLOGGING))
            (do
            (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget @l_commonStrings :START) this (JR/fget @l_commonStrings :CONSTRUCTOR))))
        (JR/invoke this :jm_init_0))
  this)

(defn jnew_2 [p_subject p_textBody ]
  (let [o (JR/alloc 'AdminEmailInfo)] (jinit_2 o p_subject p_textBody) o))

    
(defn jm_init_0 [this]
  (let [ l_adminConfigurationInterface (volatile! nil) l_contextConfigurationInterface (volatile! nil) l_emailServerConfigurationInterface (volatile! nil)]
        (vreset! l_adminConfigurationInterface (AdminConfiguration/jnew_0))
        (vreset! l_contextConfigurationInterface (JR/invoke @l_adminConfigurationInterface :jm_getContextConfigurationInterface_0))
        (vreset! l_emailServerConfigurationInterface (JR/invoke @l_contextConfigurationInterface :jm_getEmailServerConfigurationInterface_0))
        (JR/invoke this :jm_setEmailServerConfigurationInterface_1 @l_emailServerConfigurationInterface)))



