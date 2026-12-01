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

(ns EmailInfo (:require-macros [JR]))

(JR/register 'EmailInfo nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :basicEmailInfo nil)
  (JR/fdefault this :htmlAttachment nil)
  (JR/fdefault this :contentBase nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_1 [this p_basicEmailInfo]
  (let [ l_basicEmailInfo (volatile! p_basicEmailInfo) l_commonStrings (volatile! nil)]
    nil (jinitfields this)
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :EMAILLOGGING))
            (do
            (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget @l_commonStrings :START) this (JR/fget @l_commonStrings :CONSTRUCTOR))))
        (JR/invoke this :jm_init_3 @l_basicEmailInfo nil nil))
  this)

(defn jnew_1 [p_basicEmailInfo ]
  (let [o (JR/alloc 'EmailInfo)] (jinit_1 o p_basicEmailInfo) o))

    
(defn jinit_3 [this p_basicEmailInfo p_htmlAttachment p_contentBase]
  (let [ l_basicEmailInfo (volatile! p_basicEmailInfo) l_htmlAttachment (volatile! p_htmlAttachment) l_contentBase (volatile! p_contentBase) l_commonStrings (volatile! nil)]
    nil (jinitfields this)
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :EMAILLOGGING))
            (do
            (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget @l_commonStrings :START) this (JR/fget @l_commonStrings :CONSTRUCTOR))))
        (JR/invoke this :jm_init_3 @l_basicEmailInfo nil nil))
  this)

(defn jnew_3 [p_basicEmailInfo p_htmlAttachment p_contentBase ]
  (let [o (JR/alloc 'EmailInfo)] (jinit_3 o p_basicEmailInfo p_htmlAttachment p_contentBase) o))

    
(defn jm_init_3 [this p_basicEmailInfo p_htmlAttachment p_contentBase]
  (let [ l_basicEmailInfo (volatile! p_basicEmailInfo) l_htmlAttachment (volatile! p_htmlAttachment) l_contentBase (volatile! p_contentBase)]
        (JR/fset this :basicEmailInfo @l_basicEmailInfo)
        (JR/fset this :htmlAttachment @l_htmlAttachment)
        (JR/fset this :contentBase @l_contentBase)))
(JR/signature 'EmailInfo :jm_init_3 "Lorg/allbinary/logic/communication/smtp/info/BasicEmailInfo;Ljava/lang/String;Ljava/lang/String;" 'jm_init_3)

    
(defn jm_getBasicEmailInfo_0 [this]
  (let []
        (JR/fget this :basicEmailInfo)))

    
(defn jm_getHtmlAttachment_0 [this]
  (let []
        (JR/fget this :htmlAttachment)))

    
(defn jm_getContentBase_0 [this]
  (let []
        (JR/fget this :contentBase)))

    
(defn jm_toString_0 [this]
  (let []
        (str (JR/s "Email Info: \n ") (JR/s (JR/to-string-of (JR/invoke this :jm_getBasicEmailInfo_0))))))



