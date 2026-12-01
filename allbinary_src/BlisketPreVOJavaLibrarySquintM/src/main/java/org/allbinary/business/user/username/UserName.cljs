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
;; package org.allbinary.business.user.username

(ns UserName (:require-macros [JR]))

(JR/register 'UserName nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (UserName/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :userName nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (UserName/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'UserName)] (jinit_0 o) o))

    
(defn jinit_1 [this p_hashMap]
  (let [ l_hashMap (volatile! p_hashMap)]
    nil (jinitfields this)
        (JR/fset this :userName (JR/invoke @l_hashMap :jm_get_1 (JR/sget 'UserData "USERNAME"))))
  this)

(defn jnew_1 [p_hashMap ]
  (let [o (JR/alloc 'UserName)] (jinit_1 o p_hashMap) o))

    
(defn jm_isValid_0 [this]
  (let [ l_e (volatile! nil)](JR/method
        (try (do
            (JR/jreturn (JR/invoke this :jm_isValid_1 (JR/fget this :userName))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Failed to validate form" this "isUserNameValid()" @l_e)))
            (JR/jreturn false)) :else (throw jt))))))))

    
(defn jm_get_0 [this]
  (let []
        (JR/fget this :userName)))

    
(defn jm_isValid_1 [this p_aUserName]
  (let [ l_aUserName (volatile! p_aUserName) l_commonStrings (volatile! nil) l_booleanFactory (volatile! nil) l_valid (volatile! nil) l_e (volatile! nil)](JR/method
        (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
        (try (do
            (vreset! l_booleanFactory (JR/scall 'BooleanFactory :jm_getInstance_0))
            (vreset! l_valid (JR/fget @l_booleanFactory :TRUE))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VALIDATION))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "UserName: ") (JR/s @l_aUserName)) this (JR/fget @l_commonStrings :IS_VALID))))
            (if (not (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isValidRequired_3 @l_aUserName 5 (JR/sget 'UserData "MAXLEN")))
                (do
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VALIDATION))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "UserName is invalid" this (JR/fget @l_commonStrings :IS_VALID))))
                (vreset! l_valid (JR/fget @l_booleanFactory :FALSE))))
            (JR/jreturn @l_valid))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Failed to validate form" this (JR/fget @l_commonStrings :IS_VALID) @l_e)))
            (JR/jreturn false)) :else (throw jt))))))))
(JR/signature 'UserName :jm_isValid_1 "Ljava/lang/String;" 'jm_isValid_1)

    
(defn jm_getValidationInfo_1 [p_aUserName]
  (let [this nil l_aUserName (volatile! p_aUserName)](JR/method
        (if (not (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isValidRequired_3 @l_aUserName 5 (JR/sget 'UserData "MAXLEN")))
            (do
            (JR/jreturn "Please enter a User Name with more than 5 characters.<br/>")))
        (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))))



