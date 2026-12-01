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
;; package org.allbinary.logic.communication.http

(ns AcceptableResponseGenerator (:require-macros [JR]))

(JR/register 'AcceptableResponseGenerator nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (AcceptableResponseGenerator/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (AcceptableResponseGenerator/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'AcceptableResponseGenerator)] (jinit_0 o) o))

    
(defn jm_get_1 [this p_httpServletRequest]
  (let [ l_httpServletRequest (volatile! p_httpServletRequest) l_commonStrings (volatile! nil) l_acceptableResponseUtil (volatile! nil) l_acceptable (volatile! nil) l_result (volatile! nil) l_size (volatile! nil) l_index (volatile! nil) l_e (volatile! nil)](JR/method
        (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
        (try (do
            (vreset! l_acceptableResponseUtil (JR/scall 'AcceptableResponseUtil :jm_getInstance_0))
            (vreset! l_acceptable (JR/invoke @l_httpServletRequest :jm_getHeader_1 "accept"))
            (vreset! l_result (JR/invoke @l_acceptableResponseUtil :jm_getTagName_1 0))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :HTTP))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Request Type: ") (JR/s @l_acceptable)) this (JR/fget @l_commonStrings :GET))))
            (if (some? @l_acceptable)
                (do
                (vreset! l_size (JR/invoke @l_acceptableResponseUtil :jm_size_0))
                (do (vreset! l_index 0)
                    (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                    (if (== (JR/invoke @l_acceptable :jm_compareTo_1 (JR/invoke @l_acceptableResponseUtil :jm_get_1 @l_index)) 0)
                        (do
                        (vreset! l_result (JR/invoke @l_acceptableResponseUtil :jm_getTagName_1 @l_index))))))))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :HTTP))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Response Type: ") (JR/s @l_result)) this (JR/fget @l_commonStrings :GET))))
            (JR/jreturn @l_result))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :HTTPERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget @l_commonStrings :EXCEPTION) this (JR/fget @l_commonStrings :GET) @l_e)))
            (JR/jthrow @l_e)) :else (throw jt))))))))
(JR/signature 'AcceptableResponseGenerator :jm_get_1 "Ljavax/servlet/http/HttpServletRequest;" 'jm_get_1)



