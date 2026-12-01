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
;; package org.allbinary.graphics.form.item.validation

(ns TextItemUserIdentifierVisitor (:require-macros [JR]))

(JR/register 'TextItemUserIdentifierVisitor 'Visitor '[])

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

    
(defn jinit_0 [this]
  (let []
    (Visitor/jinit_0 this) (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'TextItemUserIdentifierVisitor)] (jinit_0 o) o))

    
(defn jm_visit_1 [this p_anyType]
  (let [ l_anyType (volatile! p_anyType) l_value (volatile! nil) l_charValue (volatile! nil) l_stringValidationUtil (volatile! nil) l_commonStrings (volatile! nil) l_e (volatile! nil)]
        (vreset! l_value @l_anyType)
        (if (< (JR/slength @l_value) 2)
            (do
            (vreset! l_charValue (JR/char-at @l_value 0))
            (vreset! l_stringValidationUtil (JR/scall 'StringValidationUtil :jm_getInstance_0))
            (if (JR/invoke @l_stringValidationUtil :jm_isNumber_1 @l_value)
                (do
                (JR/fget (JR/scall 'BooleanFactory :jm_getInstance_0) :TRUE))
                (if (JR/invoke this :jm_isLetter_1 @l_charValue)
                (do
                (JR/fget (JR/scall 'BooleanFactory :jm_getInstance_0) :TRUE))
                (do
                (try (do
                    (JR/invoke (JR/scall 'TextNotificationUtil :jm_getInstance_0) :jm_fireError_1 "Only Letters & Numbers Allowed"))
                    (catch :default jt (let [je (JR/caught jt)] (cond
                        (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                    (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
                    (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget @l_commonStrings :EXCEPTION) this (JR/fget @l_commonStrings :VISIT) @l_e)) :else (throw jt)))))
                (JR/fget (JR/scall 'BooleanFactory :jm_getInstance_0) :FALSE)))))
            (do
            (JR/fget (JR/scall 'BooleanFactory :jm_getInstance_0) :FALSE)))))
(JR/signature 'TextItemUserIdentifierVisitor :jm_visit_1 "Ljava/lang/Object;" 'jm_visit_1)

    
(defn jm_isLetter_1 [this p_charValue]
  (let [ l_charValue (volatile! p_charValue) l_value (volatile! nil)]
        (vreset! l_value (JR/c2i @l_charValue))
        (or (and (> @l_value 64) (< @l_value 91)) (and (> @l_value 96) (< @l_value 123)))))
(JR/signature 'TextItemUserIdentifierVisitor :jm_isLetter_1 "C" 'jm_isLetter_1)



