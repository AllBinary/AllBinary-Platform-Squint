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
;; package admin.tags

(ns DownloadItemsTag (:require-macros [JR]))

(JR/register 'DownloadItemsTag 'TableTag '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_0 [this]
  (let []
    (TableTag/jinit_0 this) (jinitfields this)
        (JR/invoke this :jm_setTagHelperFactory_1 (DownloadItemsHelperFactory/jnew_0))
        (JR/invoke this :jm_setTagRequestHelperFactory_1 (DownloadItemsRequestHelperFactory/jnew_0)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'DownloadItemsTag)] (jinit_0 o) o))

    
(defn jm_doStartTag_0 [this]
  (let [ l_parentTag (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (if (JR/invoke this :jm_isEnabled_0)
                (do
                (if (some? (JR/invoke this :jm_getCommand_0))
                    (do
                    (if (and (and (and (not (== (JR/invoke (JR/invoke this :jm_getCommand_0) :jm_compareTo_1 (JR/sget 'GLOBALS2 "BACKUP")) 0)) (not (== (JR/invoke (JR/invoke this :jm_getCommand_0) :jm_compareTo_1 (JR/sget 'GLOBALS2 "RESTORE")) 0))) (not (== (JR/invoke (JR/invoke this :jm_getCommand_0) :jm_compareTo_1 (JR/fget (JR/fget this :commonStrings) :CREATE)) 0))) (not (== (JR/invoke (JR/invoke this :jm_getCommand_0) :jm_compareTo_1 (JR/fget (JR/fget this :commonStrings) :DROP)) 0)))
                        (do
                        (vreset! l_parentTag (JR/invoke this :jm_getParent_0))
                        (JR/invoke (JR/scall 'ParentInventoryTagHelper :jm_getInstance_0) :jm_isValid_2 this @l_parentTag)
                        (JR/invoke (JR/invoke this :jm_getPropertiesHashMap_0) :jm_put_2 (JR/sget 'AbTagData "PARENT") @l_parentTag)))
                    (JR/jreturn (JR/invoke-super 'TableTag this :jm_doStartTag_0))))))
            (JR/jreturn (JR/sget 'DownloadItemsTag "SKIP_BODY")))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/scall 'AbResponseHandler :jm_sendJspTagRedirect_2 (JR/fget this :pageContext) @l_e)
            (JR/jreturn (JR/sget 'DownloadItemsTag "SKIP_BODY"))) :else (throw jt))))))))



