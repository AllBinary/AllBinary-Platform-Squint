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
;; package org.allbinary.logic.communication.smtp.event

(ns EmailEvent (:require-macros [JR]))

(JR/register 'EmailEvent 'java.util.EventObject '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :emailInfo nil)
  (JR/fdefault this :userEmailEventNameData nil)
  (JR/fdefault this :attempts 0)
  this)

    
(defn jinit_4 [this p_emailEventHandler p_userEmailEventNameData p_emailInfo p_attempts]
  (let [ l_emailEventHandler (volatile! p_emailEventHandler) l_userEmailEventNameData (volatile! p_userEmailEventNameData) l_emailInfo (volatile! p_emailInfo) l_attempts (volatile! p_attempts)]
        (JR/jsuper-init this 'java.util.EventObject [@l_emailEventHandler]) (jinitfields this)
        (JR/fset this :userEmailEventNameData @l_userEmailEventNameData)
        (JR/fset this :emailInfo @l_emailInfo))
  this)

(defn jnew_4 [p_emailEventHandler p_userEmailEventNameData p_emailInfo p_attempts ]
  (let [o (JR/alloc 'EmailEvent)] (jinit_4 o p_emailEventHandler p_userEmailEventNameData p_emailInfo p_attempts) o))

    
(defn jm_getEmailInfo_0 [this]
  (let []
        (JR/fget this :emailInfo)))

    
(defn jm_getAttempts_0 [this]
  (let []
        (JR/fget this :attempts)))

    
(defn jm_setAttempts_1 [this p_attempts]
  (let [ l_attempts (volatile! p_attempts)]
        (JR/fset this :attempts @l_attempts)))
(JR/signature 'EmailEvent :jm_setAttempts_1 "I" 'jm_setAttempts_1)

    
(defn jm_toString_0 [this]
  (let [ l_stringBuffer (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 "EmailEvent Log: \n")
        (JR/invoke @l_stringBuffer :jm_append_1 "Event Name: ")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of (JR/fget this :userEmailEventNameData)))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of (JR/invoke this :jm_getEmailInfo_0)))
        (JR/invoke @l_stringBuffer :jm_append_1 "\nNumber of Attempts: ")
        (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/invoke this :jm_getAttempts_0))
        (JR/to-string-of @l_stringBuffer)))



