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
;; package org.allbinary.business.backup

(ns BlisketBackupFactory (:require-macros [JR]))

(JR/register 'BlisketBackupFactory nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (BlisketBackupFactory/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :stringUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :directory nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :stringUtil (JR/scall 'StringUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :directory (JR/scall 'Directory :jm_getInstance_0))
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'BlisketBackupFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (BlisketBackupFactory/jstatic_instance)))

    
(defn jm_getFileBasicArrayList_1 [this p_pathString]
  (let [ l_pathString (volatile! p_pathString) l_path (volatile! nil) l_file (volatile! nil)]
        (vreset! l_path (AbPath/jnew_2 @l_pathString (JR/fget (JR/fget this :stringUtil) :EMPTY_STRING)))
        (vreset! l_file (JR/scall 'AbFile :jm_createAbFileFromAbPath_1 @l_path))
        (JR/invoke (JR/fget this :directory) :jm_search_2 @l_file true)))
(JR/signature 'BlisketBackupFactory :jm_getFileBasicArrayList_1 "Ljava/lang/String;" 'jm_getFileBasicArrayList_1)

    
(defn jm_backup_0 [this]
  (let [ l_stringBuffer (volatile! nil) l_backupPath (volatile! nil) l_path (volatile! nil) l_fileBasicArrayList (volatile! nil) l_e (volatile! nil)]
        (try (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this "backup()")
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/scall 'URLGLOBALS :jm_getWebappPath_0))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'PATH_GLOBALS :jm_getInstance_0) :BACKUP_PATH))
            (vreset! l_backupPath (JR/to-string-of @l_stringBuffer))
            (vreset! l_path (AbPath/jnew_2 @l_backupPath (JR/fget (JR/fget this :stringUtil) :EMPTY_STRING)))
            (vreset! l_fileBasicArrayList (JR/invoke this :jm_getFileBasicArrayList_1 @l_backupPath))
            (JR/invoke this :jm_backup_2 @l_fileBasicArrayList (str (JR/s (JR/invoke @l_path :jm_toFileSystemString_0)) (JR/s "backup.zip"))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "backup()" @l_e)) :else (throw jt)))))))

    
(defn jm_backupViews_0 [this]
  (let [ l_stringBuffer (volatile! nil) l_backupPath (volatile! nil) l_path (volatile! nil) l_fileBasicArrayList (volatile! nil) l_storeFrontsEntity (volatile! nil) l_storeFrontNamesBasicArrayList (volatile! nil) l_size (volatile! nil) l_nextStore (volatile! nil) l_viewsPath (volatile! nil) l_index (volatile! nil) l_e (volatile! nil)]
        (try (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this "backupViews()")
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/scall 'URLGLOBALS :jm_getWebappPath_0))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'PATH_GLOBALS :jm_getInstance_0) :BACKUP_PATH))
            (vreset! l_backupPath (JR/to-string-of @l_stringBuffer))
            (vreset! l_path (AbPath/jnew_2 @l_backupPath (JR/fget (JR/fget this :stringUtil) :EMPTY_STRING)))
            (vreset! l_fileBasicArrayList (BasicArrayListD/jnew_0))
            (vreset! l_storeFrontsEntity (JR/invoke (JR/scall 'StoreFrontsEntityFactory :jm_getInstance_0) :jm_getStoreFrontsEntityInstance_0))
            (vreset! l_storeFrontNamesBasicArrayList (JR/invoke @l_storeFrontsEntity :jm_getStoreFrontNames_0))
            (vreset! l_size (JR/invoke @l_storeFrontNamesBasicArrayList :jm_size_0))
            (vreset! l_nextStore nil)
            (vreset! l_viewsPath nil)
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                (vreset! l_nextStore (JR/invoke @l_storeFrontNamesBasicArrayList :jm_get_1 @l_index))
                (JR/invoke @l_stringBuffer :jm_delete_2 0 (JR/invoke @l_stringBuffer :jm_length_0))
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/scall 'URLGLOBALS :jm_getWebappPath_0))
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'PATH_GLOBALS :jm_getInstance_0) :VIEWS_PATH))
                (JR/invoke @l_stringBuffer :jm_append_1 @l_nextStore)
                (vreset! l_viewsPath (JR/to-string-of @l_stringBuffer))
                (JR/invoke @l_stringBuffer :jm_delete_2 0 (JR/invoke @l_stringBuffer :jm_length_0))
                (JR/invoke @l_stringBuffer :jm_append_1 "Backup Store Views: ")
                (JR/invoke @l_stringBuffer :jm_append_1 @l_nextStore)
                (JR/invoke @l_stringBuffer :jm_append_1 " from: ")
                (JR/invoke @l_stringBuffer :jm_append_1 @l_viewsPath)
                (JR/scall 'PreLogUtil :jm_put_3 (JR/to-string-of @l_stringBuffer) this "backupViews()")
                (JR/invoke @l_fileBasicArrayList :jm_addAllList_1 (JR/invoke this :jm_getFileBasicArrayList_1 @l_viewsPath))))
            (JR/invoke this :jm_backup_2 @l_fileBasicArrayList (str (JR/s (JR/invoke @l_path :jm_toFileSystemString_0)) (JR/s "backupViews.zip"))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "backupViews()" @l_e)) :else (throw jt)))))))

    
(defn jm_backupResources_0 [this]
  (let [ l_stringBuffer (volatile! nil) l_backupPath (volatile! nil) l_path (volatile! nil) l_fileBasicArrayList (volatile! nil) l_storeFrontsEntity (volatile! nil) l_storeFrontNamesBasicArrayList (volatile! nil) l_size (volatile! nil) l_nextStore (volatile! nil) l_storeFrontInterface (volatile! nil) l_resourcesPath (volatile! nil) l_index (volatile! nil) l_e (volatile! nil)]
        (try (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this "backupResources()")
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/scall 'URLGLOBALS :jm_getWebappPath_0))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'PATH_GLOBALS :jm_getInstance_0) :BACKUP_PATH))
            (vreset! l_backupPath (JR/to-string-of @l_stringBuffer))
            (vreset! l_path (AbPath/jnew_2 @l_backupPath (JR/fget (JR/fget this :stringUtil) :EMPTY_STRING)))
            (vreset! l_fileBasicArrayList (BasicArrayListD/jnew_0))
            (vreset! l_storeFrontsEntity (JR/invoke (JR/scall 'StoreFrontsEntityFactory :jm_getInstance_0) :jm_getStoreFrontsEntityInstance_0))
            (vreset! l_storeFrontNamesBasicArrayList (JR/invoke @l_storeFrontsEntity :jm_getStoreFrontNames_0))
            (vreset! l_size (JR/invoke @l_storeFrontNamesBasicArrayList :jm_size_0))
            (vreset! l_nextStore nil)
            (vreset! l_storeFrontInterface nil)
            (vreset! l_resourcesPath nil)
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                (vreset! l_nextStore (JR/invoke @l_storeFrontNamesBasicArrayList :jm_get_1 @l_index))
                (vreset! l_storeFrontInterface (JR/invoke @l_storeFrontsEntity :jm_getStoreFrontInterface_1 @l_nextStore))
                (JR/invoke @l_stringBuffer :jm_delete_2 0 (JR/invoke @l_stringBuffer :jm_length_0))
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/scall 'URLGLOBALS :jm_getWebappPath_0))
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_storeFrontInterface :jm_getCurrentHostNamePath_0))
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_storeFrontInterface :jm_getCategoryPath_0))
                (vreset! l_resourcesPath (JR/to-string-of @l_stringBuffer))
                (JR/invoke @l_stringBuffer :jm_delete_2 0 (JR/invoke @l_stringBuffer :jm_length_0))
                (JR/invoke @l_stringBuffer :jm_append_1 "Backup Store Resrouces: ")
                (JR/invoke @l_stringBuffer :jm_append_1 @l_nextStore)
                (JR/invoke @l_stringBuffer :jm_append_1 " from: ")
                (JR/invoke @l_stringBuffer :jm_append_1 @l_resourcesPath)
                (JR/scall 'PreLogUtil :jm_put_3 (JR/to-string-of @l_stringBuffer) this "backupResources()")
                (JR/invoke @l_fileBasicArrayList :jm_addAllList_1 (JR/invoke this :jm_getFileBasicArrayList_1 @l_resourcesPath))))
            (JR/invoke this :jm_backup_2 @l_fileBasicArrayList (str (JR/s (JR/invoke @l_path :jm_toFileSystemString_0)) (JR/s "backupResources.zip"))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "backupResources()" @l_e)) :else (throw jt)))))))

    
(defn jm_backupJsps_0 [this]
  (let [ l_stringBuffer (volatile! nil) l_backupPath (volatile! nil) l_path (volatile! nil) l_fileBasicArrayList (volatile! nil) l_storeFrontsEntity (volatile! nil) l_storeFrontNamesBasicArrayList (volatile! nil) l_size (volatile! nil) l_nextStore (volatile! nil) l_index (volatile! nil) l_e (volatile! nil)]
        (try (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this "backupJsps()")
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/scall 'URLGLOBALS :jm_getWebappPath_0))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'PATH_GLOBALS :jm_getInstance_0) :BACKUP_PATH))
            (vreset! l_backupPath (JR/to-string-of @l_stringBuffer))
            (vreset! l_path (AbPath/jnew_2 @l_backupPath (JR/fget (JR/fget this :stringUtil) :EMPTY_STRING)))
            (vreset! l_fileBasicArrayList (BasicArrayListD/jnew_0))
            (vreset! l_storeFrontsEntity (JR/invoke (JR/scall 'StoreFrontsEntityFactory :jm_getInstance_0) :jm_getStoreFrontsEntityInstance_0))
            (vreset! l_storeFrontNamesBasicArrayList (JR/invoke @l_storeFrontsEntity :jm_getStoreFrontNames_0))
            (vreset! l_size (JR/invoke @l_storeFrontNamesBasicArrayList :jm_size_0))
            (vreset! l_nextStore nil)
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                (vreset! l_nextStore (JR/invoke @l_storeFrontNamesBasicArrayList :jm_get_1 @l_index))
                (JR/scall 'PreLogUtil :jm_put_3 (str (JR/s "Backup Store Jsps: ") (JR/s @l_nextStore)) this "backupJsps()")
                (JR/invoke @l_stringBuffer :jm_delete_2 0 (JR/invoke @l_stringBuffer :jm_length_0))
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/scall 'URLGLOBALS :jm_getWebappPath_0))
                (JR/invoke @l_stringBuffer :jm_append_1 @l_nextStore)
                (JR/invoke @l_fileBasicArrayList :jm_addAllList_1 (JR/invoke this :jm_getFileBasicArrayList_1 (JR/to-string-of @l_stringBuffer)))))
            (JR/invoke this :jm_backup_2 @l_fileBasicArrayList (str (JR/s (JR/invoke @l_path :jm_toFileSystemString_0)) (JR/s "backupJsps.zip"))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "backupJsps()" @l_e)) :else (throw jt)))))))

    
(defn jm_backup_2 [this p_fileBasicArrayList p_zipFile]
  (let [ l_fileBasicArrayList (volatile! p_fileBasicArrayList) l_zipFile (volatile! p_zipFile) l_stringBuffer (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (JR/invoke @l_stringBuffer :jm_delete_2 0 (JR/invoke @l_stringBuffer :jm_length_0))
            (JR/invoke @l_stringBuffer :jm_append_1 "ZipFile: ")
            (JR/invoke @l_stringBuffer :jm_append_1 @l_zipFile)
            (JR/invoke @l_stringBuffer :jm_append_1 " BasicArrayList: ")
            (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/invoke @l_fileBasicArrayList :jm_size_0))
            (JR/scall 'PreLogUtil :jm_put_3 (str (JR/s "Creating Backup Zip File: ") (JR/s (JR/to-string-of @l_stringBuffer))) this "backup()")
            (JR/invoke (JR/scall 'ZipFileUtil :jm_getInstance_0) :jm_create_2 @l_zipFile @l_fileBasicArrayList)
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Created Backup Zip File" this "backup()"))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "backup()" @l_e)) :else (throw jt)))))))
(JR/signature 'BlisketBackupFactory :jm_backup_2 "Lorg/allbinary/util/BasicArrayList;Ljava/lang/String;" 'jm_backup_2)



