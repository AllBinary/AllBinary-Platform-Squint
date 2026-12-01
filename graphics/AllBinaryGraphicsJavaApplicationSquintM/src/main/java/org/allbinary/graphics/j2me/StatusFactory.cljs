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
;; package org.allbinary.graphics.j2me

(ns StatusFactory (:require-macros [JR]))

(JR/register 'StatusFactory nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (StatusFactory/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :SETSTATUS nil)
  (JR/fdefault this :STATUS_LABEL nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :SETSTATUS "setStatus")
    (JR/fset this :STATUS_LABEL "Status: ")
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'StatusFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (StatusFactory/jstatic_instance)))

    
(defn jm_setStatusNoLog_1 [this p_status]
  (let [ l_status (volatile! p_status)]
        (JR/invoke (JR/sget 'MyFrame "statusJLabel") :jm_setText_1 @l_status)))
(JR/signature 'StatusFactory :jm_setStatusNoLog_1 "Ljava/lang/String;" 'jm_setStatusNoLog_1)

    
(defn jm_setStatus_1 [this p_status]
  (let [ l_status (volatile! p_status)]
        (JR/invoke this :jm_setStatusNoLog_1 @l_status)
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (JR/fget this :STATUS_LABEL)) (JR/s @l_status)) this (JR/fget this :SETSTATUS))))
(JR/signature 'StatusFactory :jm_setStatus_1 "Ljava/lang/String;" 'jm_setStatus_1)



