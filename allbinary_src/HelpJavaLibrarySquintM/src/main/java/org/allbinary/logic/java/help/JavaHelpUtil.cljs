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
;; package org.allbinary.logic.java.help

(ns JavaHelpUtil (:require-macros [JR]))

(JR/register 'JavaHelpUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (JavaHelpUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :point nil)
  (JR/fdefault this :dimension nil)
  (JR/fdefault this :contextSensitiveHelpActionEvent nil)
  (JR/fdefault this :commonStrings nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :point (JR/jvm-new java.awt.Point 0 0))
    (JR/fset this :dimension (JR/jvm-new java.awt.Dimension 640 480))
    (JR/fset this :contextSensitiveHelpActionEvent (JR/jvm-new java.awt.event.ActionEvent (JR/jvm-new javax.swing.JLabel) java.awt.event.ActionEvent/ACTION_FIRST nil))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (JavaHelpUtil/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'JavaHelpUtil)] (jinit_0 o) o))

    
(defn jm_getHelpSet_1_oLjava_lang_String_ [this p_filePath]
  (let [ l_filePath (volatile! p_filePath) l_helpSetURI (volatile! nil) l_helpSetURL (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_helpSetURI (JR/invoke (JR/jvm-new java.io.File @l_filePath) :jm_toURI_0))
            (vreset! l_helpSetURL (JR/invoke @l_helpSetURI :jm_toURL_0))
            (JR/jreturn (JR/invoke this :jm_getHelpSet_1 @l_helpSetURL)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) (JavaHelpUtil/jm_getInstance_0) "set" @l_e)
            (JR/jreturn nil)) :else (throw jt))))))))
(JR/signature 'JavaHelpUtil :jm_getHelpSet_1 "Ljava/lang/String;" 'jm_getHelpSet_1_oLjava_lang_String_)

(declare jm_getHelpSet_1_oLjava_lang_String_ jm_getHelpSet_1_oLjava_net_URL_)
(defn jm_getHelpSet_1 [& jargs]
  (JR/overload "jm_getHelpSet_1" [["Ljava/lang/String;" jm_getHelpSet_1_oLjava_lang_String_]["Ljava/net/URL;" jm_getHelpSet_1_oLjava_net_URL_]] (rest jargs) jargs))

    
(defn jm_getHelpSet_1_oLjava_net_URL_ [this p_url]
  (let [ l_url (volatile! p_url) l_e (volatile! nil)](JR/method
        (try (do
            (JR/jreturn (JR/jvm-new javax.help.HelpSet nil @l_url)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) (JavaHelpUtil/jm_getInstance_0) "set" @l_e)
            (JR/jreturn nil)) :else (throw jt))))))))
(JR/signature 'JavaHelpUtil :jm_getHelpSet_1 "Ljava/net/URL;" 'jm_getHelpSet_1_oLjava_net_URL_)

    
(defn jm_show_1 [this p_helpSet]
  (let [ l_helpSet (volatile! p_helpSet) l_helpBroker (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_helpBroker (JR/invoke @l_helpSet :jm_createHelpBroker_0))
            (JR/invoke @l_helpBroker :jm_setLocation_1 (JR/fget this :point))
            (JR/invoke @l_helpBroker :jm_setSize_1 (JR/fget this :dimension))
            (JR/invoke (JR/jvm-new javax.help.CSH$DisplayHelpFromSource @l_helpBroker) :jm_actionPerformed_1 (JR/fget this :contextSensitiveHelpActionEvent))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "CSH Action" (JavaHelpUtil/jm_getInstance_0) "show"))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) (JavaHelpUtil/jm_getInstance_0) "show" @l_e)) :else (throw jt)))))))
(JR/signature 'JavaHelpUtil :jm_show_1 "Ljavax/help/HelpSet;" 'jm_show_1)

    
(defn jm_main_1 [p_args]
  (let [this nil l_args (volatile! p_args) l_javaHelpUtil (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_javaHelpUtil (JavaHelpUtil/jm_getInstance_0))
            (JR/invoke @l_javaHelpUtil :jm_show_1 (JR/invoke @l_javaHelpUtil :jm_getHelpSet_1 "G:/mnt/bc/mydev/working/automation/InputAutomationJavaApplication/AllBinaryInputAutomationHelp/AllBinaryInputAutomation.hs")))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            nil) :else (throw jt)))))))



