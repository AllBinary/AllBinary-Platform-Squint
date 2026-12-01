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
;; package org.allbinary.business.installer

(ns InitializeCloud (:require-macros [JR]))

(JR/register 'InitializeCloud nil '[])

(def jsv_CLOUD (atom nil))
(def jsv_CLOUD_UPDATE (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_CLOUD [] (JR/ensure-init jclinit-state jclinit) @jsv_CLOUD)
(defn jstatic_set_CLOUD [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_CLOUD v))
(defn jstatic_CLOUD_UPDATE [] (JR/ensure-init jclinit-state jclinit) @jsv_CLOUD_UPDATE)
(defn jstatic_set_CLOUD_UPDATE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_CLOUD_UPDATE v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_CLOUD "cloud/")
    (reset! jsv_CLOUD_UPDATE "cloudupdate/")
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'InitializeCloud)] (jinit_0 o) o))

    
(defn jm_initialize_5 [this p_cloud p_overwriteNewer p_overwriteAll p_current p_total]
  (let [ l_cloud (volatile! p_cloud) l_overwriteNewer (volatile! p_overwriteNewer) l_overwriteAll (volatile! p_overwriteAll) l_current (volatile! p_current) l_total (volatile! p_total) l_stringBuffer (volatile! nil) l_path (volatile! nil) l_realPath (volatile! nil) l_file (volatile! nil) l_fileBasicArrayList (volatile! nil) l_size (volatile! nil) l_portion (volatile! nil) l_start (volatile! nil) l_end (volatile! nil) l_nextFile (volatile! nil) l_index (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (if (JR/invoke (JR/scall 'AbIOSystem :jm_getInstance_0) :jm_isType_1 "com.vobject.appengine.java.io")
                (do
                (vreset! l_stringBuffer (StringMaker/jnew_0))
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/scall 'URLGLOBALS :jm_getWebappPath_0))
                (JR/invoke @l_stringBuffer :jm_append_1 @l_cloud)
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'PATH_GLOBALS :jm_getInstance_0) :DATA_PATH))
                (vreset! l_path (AbPath/jnew_2 (JR/to-string-of @l_stringBuffer) (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)))
                (JR/invoke @l_stringBuffer :jm_delete_2 0 (JR/invoke @l_stringBuffer :jm_length_0))
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/scall 'URLGLOBALS :jm_getWebappPath_0))
                (vreset! l_realPath (AbPath/jnew_2 (JR/to-string-of @l_stringBuffer) (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)))
                (vreset! l_file (JR/scall 'AbFile :jm_createAbFileFromAbPath_1 @l_path))
                (vreset! l_fileBasicArrayList (JR/invoke (JR/scall 'Directory :jm_getInstance_0) :jm_search_2 @l_file true))
                (vreset! l_size (JR/invoke @l_fileBasicArrayList :jm_size_0))
                (JR/invoke @l_stringBuffer :jm_delete_2 0 (JR/invoke @l_stringBuffer :jm_length_0))
                (JR/invoke @l_stringBuffer :jm_append_1 "Searched: ")
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_path :jm_toFileSystemString_0))
                (JR/invoke @l_stringBuffer :jm_append_1 " BasicArrayList: ")
                (JR/invoke @l_stringBuffer :jm_appendint_1 @l_size)
                (vreset! l_portion (int (JR/unchecked-add (JR/idiv @l_size @l_total) 1)))
                (vreset! l_start (JR/imul @l_portion @l_current))
                (vreset! l_end (int (JR/unchecked-add @l_start @l_portion)))
                (if (> @l_end @l_size)
                    (do
                    (vreset! l_end @l_size)))
                (JR/invoke @l_stringBuffer :jm_append_1 " Section: ")
                (JR/invoke @l_stringBuffer :jm_appendint_1 @l_start)
                (JR/invoke @l_stringBuffer :jm_append_1 " - ")
                (JR/invoke @l_stringBuffer :jm_appendint_1 @l_end)
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this "initialize()")
                (vreset! l_nextFile nil)
                (do (vreset! l_index @l_start)
                    (JR/jfor false false (< @l_index @l_end) (do (JR/vinc l_index 1 :int false))
                    (vreset! l_nextFile (JR/invoke @l_fileBasicArrayList :jm_get_1 @l_index))
                    (if (JR/invoke @l_nextFile :jm_isDirectory_0)
                        (do
                        nil)
                        (do
                        (JR/invoke (JR/scall 'FileUtil :jm_getInstance_0) :jm_copyToCloud_6 @l_nextFile @l_path @l_realPath @l_cloud @l_overwriteNewer @l_overwriteAll)))))
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Copied Files To Cloud" this "initialize()")))
            (JR/jreturn true))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Unable to copy installer files into cloud" this "initialize()" @l_e)
            (JR/jreturn false)) :else (throw jt))))))))
(JR/signature 'InitializeCloud :jm_initialize_5 "Ljava/lang/String;ZZII" 'jm_initialize_5)



